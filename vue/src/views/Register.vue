<template>
  <div class="bg">
    <div style="width:350px;background-color:rgba(255,255,255,0.3);border-radius: 5px;box-shadow: 0 0 7px rgba(0,0,0,0.2);padding:20px;">
      <el-form status-icon ref="formRef" :model="data.form" :rules="data.rules" ; label-position="top">
        <div style="margin:20px 0;text-align: center;font-weight: bold;font-size: 24px">注册界面</div>

        <el-form-item prop="username" label="账号">
          <template #label>
            <span style="color: #070343; font-size: 20px;">账号</span>
          </template>
          <el-input size="large" v-model="data.form.username" autocomplete="off" prefix-icon="User" placeholder="请输入账号"/>
        </el-form-item>

        <el-form-item prop="password" label="密码">
          <template #label>
            <span style="color: #070343; font-size: 20px;">密码</span>
          </template>
          <el-input size="large" show-password v-model="data.form.password" autocomplete="off" prefix-icon="Lock" placeholder="请输入密码"/>
        </el-form-item>
        <el-form-item prop="confirmPassword" label="密码">
          <template #label>
            <span style="color: #070343; font-size: 20px;">密码</span>
          </template>
          <el-input size="large" show-password v-model="data.form.confirmPassword" autocomplete="off" prefix-icon="Lock" placeholder="请确认密码"/>
        </el-form-item>

        <div>
          <el-button style="width: 100%;color: white;background-color: #ff9800;border: #ff9800" size="large" type="primary" @click="register">注 册</el-button>
        </div>
        <div style="text-align: right">
          已有帐号?请<a style="color: #ff9800" href="/login">登录</a>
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

const validatePass = (rule,value,callback) => {
  if (value !==data.form.password) {
    callback(new Error("密码不匹配!"))
  } else {
    callback()
  }
}

const data = reactive({
  form: {},
  rules:{
    username:[
      { required:true,message: '请输入账号',trigger:"blur" },
      {min:3,message: '至少3位',trigger:"blur"},

    ],
    password:[{ required:true,message: '请输入密码',trigger:"blur" }],
    confirmPassword:[
      {required: true, message: '请再次输入密码', trigger: "blur"},
      {validator: validatePass, trigger: "blur"}
    ]
  }
})

const register = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      request.post("/register",data.form).then(res => {
        if(res.code == 200){
          ElMessage.success("注册成功")
          router.push("/login");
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
  background-image: url('../assets/imgs/bg1.png');
  background-size: cover;
}

</style>
