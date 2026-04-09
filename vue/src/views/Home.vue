<template>
  <div class="card">您好,祝您一路顺风</div>

  <div class="card">
    <div style="font-size: 18px;margin-bottom: 20px">系统公告</div>
    <el-timeline>
      <el-timeline-item :timestamp="item.time" placement="top" v-for="item in data.noticeData">
        <h4>{{item.title}}</h4>
        <p>{{ item.content }}</p>
      </el-timeline-item>
    </el-timeline>
  </div>
</template>
<script setup>

import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";

const data = reactive({
  user:JSON.parse(localStorage.getItem("code_user")||"{}"),
  noticeData:[]
})

const loadNotice = () =>{
  request.get("/notice/selectAll").then(res=>{
     if(res.code=='200'){
       data.noticeData=res.data;
       if(data.noticeData.length>3){
         data.noticeData = data.noticeData.slice(0,3);
       }
     }else{
       ElMessage.error(res.msg);
     }
  })
}
loadNotice();
</script>
