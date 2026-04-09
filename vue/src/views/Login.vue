<template>
  <div class="bg">
    <div style="width:350px;height:400px;background-color:rgba(255,255,255,0.3);border-radius: 5px;box-shadow: 0 0 7px rgba(0,0,0,0.2);padding:20px;">
      <el-form ref="formRef" :model="data.form" :rules="data.rules" ; label-position="top">
        <div style="margin:20px 0;text-align: center;font-weight: bold;font-size: 24px">登录界面</div>

        <el-form-item prop="username" label="账号">
          <template #label><span style="color: #070343; font-size: 20px;">账号</span></template>
          <el-input size="large" v-model="data.form.username" autocomplete="off" prefix-icon="User" placeholder="请输入账号"/>
        </el-form-item>

        <el-form-item prop="password" label="密码">
          <template #label><span style="color: #070343; font-size: 20px;">密码</span></template>
          <el-input size="large" show-password v-model="data.form.password" autocomplete="off" prefix-icon="Lock" placeholder="请输入密码"/>
        </el-form-item>
        <el-form-item prop="role">
          <el-select style="width:100%" v-model="data.form.role">
            <el-option label="管理员" value="ADMIN"></el-option>
            <el-option label="普通用户" value="USER"></el-option>
          </el-select>
        </el-form-item>
        <div>
          <el-button style="width: 100%;color: white" size="large" type="primary" @click="login">登 录</el-button>
        </div>
        <div style="text-align: right">
          首次进入?请<a style="" href="/register">注册</a>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const formRef = ref();

const data = reactive({
  form: {role:'ADMIN'},
  rules:{
    username:[
      { required:true,message: '请输入账号',trigger:"blur" },
      {min:3,message: '至少3位',trigger:"blur"},

    ],
    password:[{ required:true,message: '请输入密码',trigger:"blur" }],
  }
})

const login = () => {
  formRef.value.validate(async (valid) => {
    if (valid) {
      request.post("/login",data.form).then(res => {
        if(res.code == 200){
          //存储用户信息
          localStorage.setItem("code_user",JSON.stringify(res.data||{}));
          ElMessage.success("登陆成功")
          router.push("/");
        }else {
          ElMessage.error(res.msg);
        }
      })
    }
  })
}

</script>
<style scoped>
.bg{
  overflow: hidden;
  display: flex;
  justify-content: center;
  align-items: center;

  height: 100vh;
  background-image: url('../assets/imgs/bg.png');
  background-size: cover;
}

</style>
