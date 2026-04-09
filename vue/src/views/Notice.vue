<template>
  <div>
    系统公告
    <div class="card" style="margin-bottom: 5px">
      <el-input clearable @clear="load" style="width: 240px;margin-right: 5px" v-model = "data.title" placeholder="请输入标题查询" :prefix-icon="Search"></el-input>
      <el-button type="primary" @click="load">查 询</el-button>
      <el-button type="warning" @click="reset">重 置</el-button>
    </div>

  </div>
  <div class="card" style="margin-bottom: 5px">
    <el-table :data="data.tableData" style="width: 100%" :header-cell-style="{fontWeight: 'bold',color:'black'}">
      <el-table-column type="selection" width="55" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="content" label="公告内容"  />
      <el-table-column prop="time" label="发布时间"  />
      <el-table-column label="操作" width="100">
        <template #default="scope">
          <el-button type="primary" icon="Edit" circle @click="handleEdit(scope.row)"></el-button>
          <el-button type="danger" icon="Delete" circle @click="del(scope.row.id)"></el-button>
        </template>

      </el-table-column>




    </el-table>
  </div>
</template>
<script setup>
import {Search} from "@element-plus/icons-vue";
import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('code_user')||"{}"),
  title:null,
  pageNum:1,
  pageSize:5,
  total:0,
  tableData:[],
})

const load = () => {
  request.get('/notice/selectPage',{
    params:{
      pageNum:data.pageNum,
      pageSize:data.pageSize,
      title:data.title,

    }
  }).then(res => {
    if(res.code === '200'){
      data.tableData=res.data?.list
      data.total=res.data?.total
    }else{
      ElMessage.error(res.msg)
    }
  })
}
</script>
