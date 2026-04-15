<template>

  <div>
    <!--头部-->
    <div style="height:60px;display:flex;">
      <div style="width: 260px; color: #ffffff;display:flex;align-items:center;padding:15px;background-color: #3a456b">
        <img style="width:40px;height: 40px;border-radius:50%" src=" @/assets/imgs/tubiao.png" alt="">
        <span style="font-size: 24px;font-weight: bold;margin-left:10px">
          后台管理系统
        </span>
      </div>

      <div style="flex: 1;display:flex;align-items:center;padding-left: 20px; border-bottom: 1px solid #ddd">
        <span @click="router.push('/manager/home')" style="margin-right: 5px;color: black;cursor: pointer">首页 </span>/
        <span style="margin-left: 5px">{{ router.currentRoute.value.meta.name }}</span>
      </div>
      <div style="width: fit-content; ;padding-right:20px;display: flex;align-items: center;border-bottom: 1px solid #ddd">
        <el-dropdown>
          <div style="display: flex;align-items: center">
            <img v-if="data.user?.avatar" style="width: 40px;height: 40px;border-radius: 50%" :src="data.user?.avatar"/>
            <img v-else style="width: 40px;height: 40px;border-radius: 50%" src="https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png" alt="">
            <span style="margin-left: 5px">{{data.user?.name}}</span>
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="router.push('/manager/person')">个人信息</el-dropdown-item>
              <el-dropdown-item @click="router.push('/manager/updatePassword')">修改密码</el-dropdown-item>
              <el-dropdown-item @click="logout">退出登录</el-dropdown-item>

            </el-dropdown-menu>
          </template>
        </el-dropdown>

        </div>
    </div>
    <!--结束-->
    <!--下方-->
    <div style="display:flex;">
      <!--菜单-->
      <div style="width: 260px;box-shadow: 0 0 8px rgba(0,0,0,0.12); ">
        <el-menu router :default-openeds="['1','2']" :default-active="router.currentRoute.value.path" style="min-height: calc(100vh - 60px)">
          <el-menu-item index="/manager/home">
            <el-icon><house/></el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-sub-menu index="1">
            <template #title>
              <el-icon><Monitor /></el-icon>
              <span>信息管理</span>
            </template>
            <el-menu-item index="/manager/notice" v-if="data.user.role==='ADMIN' ">系统公告</el-menu-item>
            <el-menu-item index="/manager/notice" v-else>公告</el-menu-item>
            <el-menu-item index="/manager/Category">分类</el-menu-item>
            <el-menu-item index="/manager/introduction" >评论</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="2" v-if="data.user.role==='ADMIN' ">
            <template #title>
              <el-icon><User /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item index="/manager/admin">管理员信息</el-menu-item>
            <el-menu-item index="/manager/user">普通用户信息</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </div>
      <!--结束-->

      <!--数据渲染区域-->
      <div style="flex: 1;width: 0; padding: 10px;background-color: #bcb8b8">
        <RouterView @UpdateUser ="updateUser"/>
      </div>
      <!--结束-->

      <!--菜单-->
      <div></div>
      <!--结束-->

    </div>
    <!--结束-->

  </div>

</template>
1
<script setup>
import router from "@/router/index.js";
import {reactive} from "vue";


const data = reactive({
  user: JSON.parse(localStorage.getItem('code_user')||"{}"),
})
if(!data.user?.id){
  location.href = "/login";
}
const logout = () => {
  localStorage.removeItem("code_user");
  location.href = "/login";
}

const updateUser = () => {
  data.user = JSON.parse(localStorage.getItem("code_user")||"{}");
}

</script>

<style>
.el-menu{
  background-color: #3a456b;
  border-color: #3a456b;

}
.el-sub-menu__title{
  background-color: #3a456b;
  color: #ffffff;
}
.el-menu-item{
  height: 50px;
  color: #ffffff;
}
.el-menu .is-active{
  background-color: #ca8933;
  color: #a61cc3;
}
.el-sub-menu__title:hover{
  background-color: #3a456b;
}
.el-menu-item:not(.is-active):hover{
  background-color: #8b9bda;
  color: #ffffff;
}
.el-dropdown{
  cursor: pointer;
}
.el-tooltip__trigger{
  outline: none;
}
.el-menu--inline .el-menu-item{
  padding-left: 48px !important;
}
</style>
