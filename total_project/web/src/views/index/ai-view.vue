<template>
  <div class="content-list">
    <div class="list-title">开始进行AI大模型分析，帮助职业规划，行业分析</div>
    <a-spin :spinning="loading" style="min-height: 200px;">
      <div class="list-content">
      <div class="edit-view">
        <div class="item flex-view">
          <div class="label">期望职业</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.thing" placeholder="请输入期望职业" maxlength="20" class="input-dom">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">期望薪资</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.salary" placeholder="请输入期望薪资" maxlength="100" class="input-dom web-input">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">是否双休</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.weekendsOff" placeholder="请输入是否双休" maxlength="100" class="input-dom web-input">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">您的学历</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.background" placeholder="请输入您的学历" maxlength="100" class="input-dom web-input">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">毕业学校</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.education" placeholder="请输入毕业学校" maxlength="100" class="input-dom web-input">
          </div>
        </div>
        <div class="item flex-view">
          <div class="label">您的技术栈</div>
          <div class="right-box">
            <input type="text" v-model="tData.form.technologyStack" placeholder="请输入您的技术栈" maxlength="100" class="input-dom web-input">
          </div>
        </div>
        <button class="save mg" @click="submit()">开始进行分析</button>
      </div>
    </div>
    </a-spin>



    <br><br>
    <div class="list-title">分析结果</div>
    <a-spin :spinning="loading" style="min-height: 200px;">
      <div class="list-content">
        <div class="edit-view">
          <div class="item flex-view">
            <div class="label">推荐的职位名称</div>
            <div class="right-box">
              <input type="text" v-model="tData2.jobTitle" maxlength="200" class="input-dom">
            </div>
          </div>
          <div class="item flex-view">
            <div class="label">职位的主要职责和日常工作内容</div>
            <div class="right-box">
              <input type="text" v-model="tData2.jobDescription"  maxlength="200" class="input-dom web-input">
            </div>
          </div>
          <div class="item flex-view">
            <div class="label">技能介绍</div>
            <div class="right-box">
              <input type="text" v-model="tData2.requiredSkills"  maxlength="200" class="input-dom web-input">
            </div>
          </div>
          <div class="item flex-view">
            <div class="label">薪资范围</div>
            <div class="right-box">
              <input type="text" v-model="tData2.averageSalary" maxlength="200" class="input-dom web-input">
            </div>
          </div>
          <div class="item flex-view">
            <div class="label">职业发展路径</div>
            <div class="right-box">
              <input type="text" v-model="tData2.careerPath" maxlength="200" class="input-dom web-input">
            </div>
          </div>
          <div class="item flex-view">
            <div class="label">相关职位</div>
            <div class="right-box">
              <input type="text" v-model="tData2.relatedPositions"  maxlength="200" class="input-dom web-input">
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
  detailApi, createApi, updateApi, aiSearch
} from '/src/api/resume'
import {BASE_URL} from "/src/store/constants";
import {BASE_URL_VUE} from "/src/store/constants";
import {useUserStore} from "/src/store";
import AvatarIcon from '/src/assets/images/avatar.jpg'//设置默认头像

const router = useRouter();
const userStore = useUserStore();

let loading = ref(false)
let tData = reactive({
  form:{
    thing: undefined,
    salary: undefined,
    weekendsOff: undefined,
    background: undefined,
    education: undefined,
    technologyStack: undefined,
  }
})

let tData2 = ref({
    jobTitle:'',
    jobDescription: '',
    requiredSkills: '',
    averageSalary: '',
    careerPath: '',
    relatedPositions: '',
})

onMounted(()=>{
  // getAiDetail()
})

//Z：获取分析信息
const getAiDetail = (data) => {
  loading.value = true

  //创建新的对象确保响应式更新
  const newData = {
    jobTitle: data.jobTitle || '',
    jobDescription: data.jobDescription || '',
    requiredSkills: data.requiredSkills || '',
    averageSalary: data.averageSalary || '',
    careerPath: data.careerPath || '',
    relatedPositions: data.relatedPositions || '',
  }

  //替换整个对象触发更新
  tData2.value = newData

  loading.value = false
}


const submit =()=> {
  let formData = new FormData()
  if (tData.form.thing) {
    formData.append('thing', tData.form.thing)
  }
  if (tData.form.salary) {
    formData.append('salary', tData.form.salary)
  }
  if (tData.form.weekendsOff) {
    formData.append('weekendsOff', tData.form.weekendsOff)
  }
  if (tData.form.background) {
    formData.append('background', tData.form.background)
  }
  if (tData.form.education) {
    formData.append('education', tData.form.education)
  }
  if (tData.form.technologyStack) {
    formData.append('technologyStack', tData.form.technologyStack)
  }

  aiSearch(formData).then(res => {
    message.success('ai分析成功')
    getAiDetail(res.data)
  }).catch(err => {
    console.log(err)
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
