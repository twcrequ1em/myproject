<template>
  <div class="page">
    <div class="card" style="margin-bottom: 5px">
      <el-input clearable @clear="load" style="width: 240px;margin-right: 5px" v-model="data.title"
                placeholder="请输入标题查询" :prefix-icon="Search"></el-input>
      <el-button type="primary" @click="load">查 询</el-button>
      <el-button type="warning" @click="reset">重 置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px" v-if="data.user.role==='ADMIN' ">
      <el-button type="primary" @click="handleAdd">新 增</el-button>
    </div>

    <el-dialog title="评论" v-model="data.formVisible" width="60%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="80px"
               style="padding:20px 30px 20px 0">
        <el-form-item prop="img" label="附图">
          <el-upload
            action="http://localhost:9999/files/upload"
            :headers="{token:data.user.token}"
            :on-success="handleFileSuccess"
            :list-type="picture"
          >
            <el-button type="primary">附加图片</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item prop="title" label="标题">
          <el-input v-model="data.form.title" autocomplete="off" placeholder="请输入标题"/>
        </el-form-item>
        <el-form-item prop="categoryId" label="分类">
          <el-select v-model="data.form.category_id" placeholder="选择分类" style="width: 240px">
            <el-option
              v-for="item in data.categoryData"
              :key="item.id"
              :label="item.title"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item prop="content" label="评论内容">
          <div style="border: 1px solid #ccc;width: 100%">
            <Toolbar
              style="border-bottom: 1px solid #ccc"
              :editor="editorRef"
              :mode="mode"
            />
            <Editor
              style="height: 450px;;overflow: hidden;"
              v-model="data.form.content"
              :mode="mode"
              :defaultConfig="editorConfig"
              @onCreated="handleCreated"
            />
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 认</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog title="评论" v-model="data.viewVisible" width="60%" destroy-on-close>
      <div v-html="data.content"></div>
    </el-dialog>
    <div class="card" style="margin-bottom: 5px">
      <el-table :data="data.tableData" style="width: 100%"
                :header-cell-style="{fontWeight: 'bold',color:'black'}">
        <el-table-column type="selection" width="55"/>
        <el-table-column label="预览" width="80">
          <template #default="scope">
            <el-image v-if="scope.row.img" :src="scope.row.img" :preview-src-list="[scope.row.img]" :preview-teleported="true" style="width:50px;height:50px;border-radius:7px;display: block" />
          </template>
        </el-table-column>
        <el-table-column prop="title" label="标题"/>
        <el-table-column prop="categoryTitle" label="分类"/>
        <el-table-column prop="content" label="评论内容">
          <template v-slot="scope">
            <el-button type="primary" @click="viewContent(scope.row.content)">点击查看</el-button>
          </template>
        </el-table-column>
        <el-table-column prop="time" label="发布时间"/>
        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button type="primary" icon="Edit" circle @click="handleEdit(scope.row)"></el-button>
            <el-button type="danger" icon="Delete" circle @click="del(scope.row.id)"></el-button>
          </template>

        </el-table-column>
      </el-table>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-pagination
        v-model:current-page="data.pageNum"
        v-model:page-size="data.pageSize"
        :page-size="data.pageSize"
        layout="total,sizes, prev, pager, next,jumper"
        :page-sizes="[10, 20, 30, 40]"
        :total="data.total"
        @current-change="load"
        @size-change="load"
      />
    </div>

  </div>
</template>
<script setup>

import {Search} from "@element-plus/icons-vue";
import {onBeforeUnmount,reactive, ref,shallowRef} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import '@wangeditor/editor/dist/css/style.css';
import {Editor,Toolbar} from "@wangeditor/editor-for-vue";
const formRef = ref();
const data = reactive({
  user: JSON.parse(localStorage.getItem('code_user') || "{}"),
  title: null,
  pageNum: 1,
  pageSize: 5,
  total: 0,
  tableData: [],
  form: {},
  formVisible: false,
  content:null,
  viewVisible: false,
  categoryData:[],
  rules: {
    title: [{required: true, message: '请输入标题', trigger: "blur"}],
    content: [{required: true, message: '请输入内容', trigger: "blur"}],

  }
})

const editorRef = shallowRef()
const mode = 'default'
const editorConfig = { MENU_CONF:{} }

editorConfig.MENU_CONF['uploadImage'] = {
  headers: {
    token: data.user.token,
  },
  server:'http://localhost:9999/files/wang/upload',
  fieldName:'file'
}
onBeforeUnmount(() => {
  const editor = editorRef.value;
  if (editor==null) return
  editor.destroy()
})
const handleCreated = (editor) => {
  editorRef.value = editor;
}
const loadCategory = () =>{
  request.get('/category/selectAll' ).then(res => {
    if (res.code === '200') {
      data.categoryData = res.data
    }else{
      ElMessage.error(res.msg)
    }
  })
}
loadCategory()
const load = () => {
  request.get('/introduction/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      title: data.title,
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list;
      data.total = res.data?.total;
    } else {
      ElMessage.error(res.msg)
    }
  })
}
load()
const add = () => {
  request.post('/introduction/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('新增成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}




const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row));
  data.formVisible = true
}

const del = (id) => {
  ElMessageBox.confirm('无法恢复!确认删除?', '注意!', {type: 'warning'}).then(res => {
    request.delete(`/introduction/delete/${id}`).then(res => {
      if (res.code === '200') {
        ElMessage.success('删除成功')
        load()
      } else {
        ElMessage.error(res.msg);
      }
    })
  }).catch(err => {
  })
}
const update = () => {
  request.put('/introduction/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('更新成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const save = () => {
  formRef.value.validate(valid => {
    if (valid) {
      data.form.id ? update() : add()
    }
  })
}

const viewContent = (content) => {
  data.content = content;
  data.viewVisible = true
}

const reset = () => {
  data.title=null;
  load()
}

const handleFileSuccess = (res) => {
  data.form.img = res.data;
}

const handleAdd = () => {
  data.form = {}
  data.formVisible = true
  data.form.pageNum = 1
}
</script>
