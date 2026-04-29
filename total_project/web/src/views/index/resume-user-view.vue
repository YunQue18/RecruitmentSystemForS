<template>
  <div class="content-list">
    <div class="list-title">求职者简历</div>
    <a-spin :spinning="loading" style="min-height: 200px;">
      <div class="list-content">
      <div class="edit-view">
        <div class="item flex-view">
          <div class="label">头像</div>
          <div class="right-box avatar-box flex-view">
            <img v-if="tData.form && tData.form.avatar" :src="tData.form.avatar" class="avatar">
            <img v-else :src="AvatarIcon" class="avatar">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">姓名</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.name" >
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">性别</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.sex" >
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">生日</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.birthday">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">学历</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.education">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">毕业学校</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.school" >
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">手机号</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.mobile">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">邮箱</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.email">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">简历附件</div>
          <div class="right-box" style="display: flex;flex-direction: row;">
            <a v-if="tData.form.raw" :href="tData.form.downloadUrl" style="margin-top: 6px;">点击查看附件简历</a>
          </div>
        </div>
      </div>
    </div>
    </a-spin>
  </div>
</template>

<script setup>
import {message} from "ant-design-vue";
import {
  detailApi, createApi, updateApi
} from '/src/api/resume'
import {BASE_URL} from "/src/store/constants";
import {BASE_URL_VUE} from "/src/store/constants";
import {useUserStore} from "/src/store";
import AvatarIcon from '/src/assets/images/avatar.jpg'//设置默认头像

const route = useRoute();
const router = useRouter();
const userStore = useUserStore();

let userId = ref(null); // 定义 userId 为响应式变量
let loading = ref(false)
let tData = reactive({
  form:{
    id: undefined,
    name: undefined,
    sex: undefined,
    birthday: undefined,
    education: undefined,
    avatar: undefined,
    avatarFile: undefined,
    rawFile: undefined,
    raw: undefined,
    email: undefined,
    mobile: undefined,
    description: undefined,
    downloadUrl: undefined,
  }
})

onMounted(()=>{
  // 提取 query 中的 id 值，并赋值给 userId
  userId.value = route.query.id.trim(); // 获取 URL 中的 id 并去除前后空格
  getDetail()
})

//Z：获取个人信息（这里需要解析数据，判断图片名称是否传过来，若传过来则解析。没有则用默认图片）
const getDetail =()=> {
  loading.value = true
  detailApi({userId: userId.value}).then(res => {
    if(res.data){
      tData.form = res.data
      if (res.data.cover) {
        tData.form.avatar = BASE_URL_VUE  + "/src/assets/resumeZ/"+res.data.cover
      }
      if(tData.form.raw) {
        tData.form.downloadUrl = BASE_URL_VUE + "/src/assets/resumeZ/"+ tData.form.raw
      }
    }

    loading.value = false
  }).catch(err => {
    console.log(err)
    loading.value = false
  })
}

</script>

<style scoped lang="less">
input, textarea {
  border-style: none;
  outline: none;
  margin: 0;
  padding: 0;
}

.flex-view {
  display: -webkit-box;
  display: -ms-flexbox;
  display: flex;
}

.content-list {
  -webkit-box-flex: 1;
  -ms-flex: 1;
  flex: 1;

  .list-title {
    color: #152844;
    font-weight: 600;
    font-size: 18px;
    line-height: 48px;
    height: 48px;
    margin-bottom: 4px;
    border-bottom: 1px solid #cedce4;
  }

  .edit-view {
    .item {
      -webkit-box-align: center;
      -ms-flex-align: center;
      align-items: center;
      margin: 24px 0;

      .label {
        width: 100px;
        color: #152844;
        font-weight: 600;
        font-size: 14px;
      }

      .right-box {
        -webkit-box-flex: 1;
        -ms-flex: 1;
        flex: 1;
      }

      .avatar {
        width: 64px;
        height: 64px;
        border-radius: 50%;
        margin-right: 16px;
      }

      .change-tips {
        -webkit-box-align: center;
        -ms-flex-align: center;
        align-items: center;
        -ms-flex-wrap: wrap;
        flex-wrap: wrap;
      }

      label {
        color: #4684e2;
        font-size: 14px;
        line-height: 22px;
        height: 22px;
        cursor: pointer;
        width: 100px;
        display: block;
      }

      .tip {
        color: #6f6f6f;
        font-size: 14px;
        height: 22px;
        line-height: 22px;
        margin: 0;
        width: 100%;
      }

      .right-box {
        -webkit-box-flex: 1;
        -ms-flex: 1;
        flex: 1;
      }

      .input-dom {
        width: 400px;
      }

      .input-dom {
        background: #f8fafb;
        border-radius: 4px;
        height: 40px;
        line-height: 40px;
        font-size: 14px;
        color: #152844;
        padding: 0 12px;
      }

      .tip {
        font-size: 12px;
        line-height: 16px;
        color: #6f6f6f;
        height: 16px;
        margin-top: 4px;
      }

      .intro {
        resize: none;
        background: #f8fafb;
        width: 100%;
        padding: 8px 12px;
        height: 82px;
        line-height: 22px;
        font-size: 14px;
        color: #152844;
      }
    }

    .save {
      background: #4684e2;
      border-radius: 32px;
      width: 96px;
      height: 32px;
      line-height: 32px;
      font-size: 14px;
      color: #fff;
      border: none;
      outline: none;
      cursor: pointer;
    }

    .mg {
      margin-left: 100px;
    }
  }
}

</style>
