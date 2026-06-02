<template>
	<div class="edit_view" :style='{}'>
        <div class="breadcrumb-wrapper" style="width: 100%;">
            <div class="bread_view">
                <el-breadcrumb separator="Ξ" class="breadcrumb">
                    <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
                    <el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
                </el-breadcrumb>
            </div>
        </div>
		<el-form ref="formRef" :model="form" class="add_form" label-width="120px" :rules="rules">
			<el-row>
				<el-col :span="12">
					<el-form-item label="赛事名称" prop="jingsaimingcheng">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.jingsaimingcheng?true:false"
							v-model="form.jingsaimingcheng" 
							placeholder="请选择赛事名称"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in jingsaimingchengLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="赛事级别" prop="jingsaidengji">
						<el-input class="list_inp"
                                  v-model="form.jingsaidengji"
                                  placeholder="赛事级别"
                                  type="text"
							      :readonly="!isAdd||disabledForm.jingsaidengji?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="12">
					<el-form-item label="项目分类" prop="xiangmufenlei">
						<el-input class="list_inp"
                                  v-model="form.xiangmufenlei"
                                  placeholder="项目分类"
                                  type="text"
							      :readonly="!isAdd||disabledForm.xiangmufenlei?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="赛事图片" prop="jingsaitupian">
						<uploads
							:disabled="!isAdd||disabledForm.jingsaitupian?true:false"
							action="file/upload" 
							tip="请上传赛事图片"
							style="width: 100%;text-align: left;"
							:fileUrls="form.jingsaitupian?form.jingsaitupian:''" 
							@change="jingsaitupianUploadSuccess">
						</uploads>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="参赛人数" prop="jingsairenshu">
						<el-input class="list_inp"
                                  v-model="form.jingsairenshu"
                                  placeholder="参赛人数"
                                  type="text"
							      :readonly="!isAdd||disabledForm.jingsairenshu?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="12">
					<el-form-item label="赛事时间" prop="jingsaishijian">
						<el-input class="list_inp"
                                  v-model="form.jingsaishijian"
                                  placeholder="赛事时间"
                                  type="text"
							      :readonly="!isAdd||disabledForm.jingsaishijian?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="附件" prop="fujian">
						<uploads
							:disabled="!isAdd||disabledForm.fujian?true:false"
							type="file"
							action="file/upload" 
							tip="请上传附件" 
							:limit="1" 
							style="width: 100%;text-align: left;"
							:fileUrls="form.fujian?form.fujian:''" 
							@change="fujianUploadSuccess">
						</uploads>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="学生账号" prop="xueshengzhanghao">
						<el-input class="list_inp"
                                  v-model="form.xueshengzhanghao"
                                  placeholder="学生账号"
                                  type="text"
							      :readonly="!isAdd||disabledForm.xueshengzhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="12">
					<el-form-item label="学生姓名" prop="xueshengxingming">
						<el-input class="list_inp"
                                  v-model="form.xueshengxingming"
                                  placeholder="学生姓名"
                                  type="text"
							      :readonly="!isAdd||disabledForm.xueshengxingming?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="12">
					<el-form-item label="专业" prop="zhuanye">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.zhuanye?true:false"
							v-model="form.zhuanye" 
							placeholder="请选择专业"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in zhuanyeLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="班级" prop="banji">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.banji?true:false"
							v-model="form.banji" 
							placeholder="请选择班级"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in banjiLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
			</el-row>
			<div class="formModel_btn_box">
				<el-button class="formModel_cancel" @click="backClick">取消</el-button>
				<el-button class="formModel_confirm"
                           @click="save"
                           type="success"
				>
					保存
				</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		watch,
		onUnmounted,
		onMounted,
		nextTick,
		computed
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
    import moment from "moment";
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const route = useRoute()
	const router = useRouter()
	//基础信息
	const tableName = 'baomingxiangmu'
	const formName = '报名项目'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//form表单
	const form = ref({
		jingsaimingcheng: '',
		jingsaidengji: '',
		xiangmufenlei: '',
		jingsaitupian: '',
		jingsairenshu: '',
		jingsaishijian: '',
		fujian: '',
		sfsh: '',
		shhf: '',
		xueshengzhanghao: '',
		xueshengxingming: '',
		zhuanye: '',
		banji: '',
		crossuserid: '',
		crossrefid: '',
	})
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const disabledForm = ref({
		jingsaimingcheng : false,
		jingsaidengji : false,
		xiangmufenlei : false,
		jingsaitupian : false,
		jingsairenshu : false,
		jingsaishijian : false,
		fujian : false,
		sfsh : false,
		shhf : false,
		xueshengzhanghao : false,
		xueshengxingming : false,
		zhuanye : false,
		banji : false,
		crossuserid : false,
		crossrefid : false,
	})
	const isAdd = ref(false)
	//表单验证
	const rules = ref({
		jingsaimingcheng: [
			{required: true,message: '请输入',trigger: 'blur'}, 
		],
		jingsaidengji: [
		],
		xiangmufenlei: [
		],
		jingsaitupian: [
		],
		jingsairenshu: [
		],
		jingsaishijian: [
			{required: true,message: '请输入',trigger: 'blur'}, 
		],
		fujian: [
		],
		sfsh: [
		],
		shhf: [
		],
		xueshengzhanghao: [
		],
		xueshengxingming: [
		],
		zhuanye: [
		],
		banji: [
		],
		crossuserid: [
		],
		crossrefid: [
		],
	})
	//赛事名称列表
	const jingsaimingchengLists = ref([])
	//赛事图片上传回调
	const jingsaitupianUploadSuccess=(e)=>{
		form.value.jingsaitupian = e
	}
	//附件上传回调
	const fujianUploadSuccess=(e)=>{
		form.value.fujian = e
	}
	//专业列表
	const zhuanyeLists = ref([])
	//班级列表
	const banjiLists = ref([])
	//methods

	//methods
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init = (formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null) => {
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			// getInfo()
			for(let x in row){
				if(x=='jingsaimingcheng'){
					form.value.jingsaimingcheng = row[x];
					disabledForm.value.jingsaimingcheng = true;
					continue;
				}
				if(x=='jingsaidengji'){
					form.value.jingsaidengji = row[x];
					disabledForm.value.jingsaidengji = true;
					continue;
				}
				if(x=='xiangmufenlei'){
					form.value.xiangmufenlei = row[x];
					disabledForm.value.xiangmufenlei = true;
					continue;
				}
				if(x=='jingsaitupian'){
					form.value.jingsaitupian = row[x];
					disabledForm.value.jingsaitupian = true;
					continue;
				}
				if(x=='jingsairenshu'){
					form.value.jingsairenshu = row[x];
					disabledForm.value.jingsairenshu = true;
					continue;
				}
				if(x=='jingsaishijian'){
					form.value.jingsaishijian = row[x];
					disabledForm.value.jingsaishijian = true;
					continue;
				}
				if(x=='fujian'){
					form.value.fujian = row[x];
					disabledForm.value.fujian = true;
					continue;
				}
				if(x=='xueshengzhanghao'){
					form.value.xueshengzhanghao = row[x];
					disabledForm.value.xueshengzhanghao = true;
					continue;
				}
				if(x=='xueshengxingming'){
					form.value.xueshengxingming = row[x];
					disabledForm.value.xueshengxingming = true;
					continue;
				}
				if(x=='zhuanye'){
					form.value.zhuanye = row[x];
					disabledForm.value.zhuanye = true;
					continue;
				}
				if(x=='banji'){
					form.value.banji = row[x];
					disabledForm.value.banji = true;
					continue;
				}
				if(x=='crossuserid'){
					form.value.crossuserid = row[x];
					disabledForm.value.crossuserid = true;
					continue;
				}
				if(x=='crossrefid'){
					form.value.crossrefid = row[x];
					disabledForm.value.crossrefid = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
		}
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('xueshengzhanghao') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.xueshengzhanghao = json.xueshengzhanghao
				disabledForm.value.xueshengzhanghao = true;
			}
			if(json.hasOwnProperty('xueshengxingming') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.xueshengxingming = json.xueshengxingming
				disabledForm.value.xueshengxingming = true;
			}
			if(json.hasOwnProperty('zhuanye') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.zhuanye = json.zhuanye
				disabledForm.value.zhuanye = true;
			}
			if(json.hasOwnProperty('banji') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.banji = json.banji
				disabledForm.value.banji = true;
			}
            if (localStorage.getItem('autoSave')) {
                localStorage.removeItem('autoSave')
                save()
            }
		})
		context?.$http({
			url: `option/jingsaixiangmu/jingsaimingcheng`,
			method: 'get'
		}).then(res=>{
			jingsaimingchengLists.value = res.data.data
		})
		context?.$http({
			url: `option/zhuanye/zhuanye`,
			method: 'get'
		}).then(res=>{
			zhuanyeLists.value = res.data.data
		})
		context?.$http({
			url: `option/banji/banji`,
			method: 'get'
		}).then(res=>{
			banjiLists.value = res.data.data
		})
	}
	//初始化
	//取消
	const backClick = () => {
		history.back()
	}
	//提交
	const save=()=>{
		if(form.value.jingsaitupian!=null) {
			form.value.jingsaitupian = form.value.jingsaitupian.replace(new RegExp(context?.$config.url,"g"),"");
		}
		if(form.value.fujian!=null) {
			form.value.fujian = form.value.fujian.replace(new RegExp(context?.$config.url,"g"),"");
		}
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = context?.$toolUtil.storageGet('userid')
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(res=>{
                                context?.$toolUtil.message(`操作成功`,'success')
                                history.back()
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(res=>{
                        context?.$toolUtil.message(`操作成功`,'success')
                        history.back()
					})
				}
			}
		})
	}
	//修改跨表数据
	const changeCrossData=(row)=>{
        if(type.value == 'cross'){
            context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
	onMounted(()=>{
		type.value = route.query.type?route.query.type:'add'
		let row = null
		let table = null
		let statusColumnName = null
		let tips = null
		let statusColumnValue = null
		if(type.value == 'cross'){
			row = context?.$toolUtil.storageGet('crossObj')?JSON.parse(context?.$toolUtil.storageGet('crossObj')):{}
			table = context?.$toolUtil.storageGet('crossTable')
			statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
			tips = context?.$toolUtil.storageGet('crossTips')
			statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
		}
		init(route.query.id?route.query.id:null, type.value,'', row, table, statusColumnName, tips, statusColumnValue)
	})
    onUnmounted(()=>{
        Object.keys(localStorage).map(item=>{
            if(item.startsWith('cross')){
                localStorage.removeItem(item)
            }
        })
    })
</script>
<style lang="scss" scoped>
	// 面包屑盒子
	.bread_view {
		:deep(.breadcrumb) {
			.el-breadcrumb__separator {
			}
			.first_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
			.second_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
		}
	}
	// 表单
	.add_form{
		// form item
		:deep(.el-form-item) {
			//label
			.el-form-item__label {
			}
			// 内容盒子
			.el-form-item__content {
				// 输入框
				.list_inp {

				}
				// 下拉框
				.list_sel {
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
						}
					}
				}
				//图片上传样式
				.el-upload-list  {
					//提示语
					.el-upload__tip {
					}
					//外部盒子
					.el-upload--picture-card {
						//图标
						.el-icon{
						}
					}
					.el-upload-list__item {
					}
				}
				//文件上传样式
				.upload-demo {
					width: 100%;
					//外部盒子
					.el-upload-dragger {
					}
					//图标
					.el-icon--upload {
					}
					//提示文字
					.el-upload__text {
						em {
						}
					}
					//提示文字
					.el-upload__tip {
					}
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.formModel_cancel {
		}
		.formModel_cancel:hover {
		}
		
		.formModel_confirm {
		}
		.formModel_confirm:hover {
		}
	}
</style>
<style lang="scss">
.edit_view {
    width: 1200px;
    margin: 20px auto;
    padding: 20px 20px 20px ;
    background: #fff;
    overflow: hidden;
    border: 0px solid #eee;
    font-size: 16px;
    color:#666;
}
.edit_view .add_form{
    width: 100%;
    padding: 30px;
    border:0px solid #eee
}
.edit_view .add_form .el-form-item{
    margin: 0px 0px 20px;
    display: flex;
}
.edit_view .add_form .el-form-item .el-form-item__label{
    width: 150px;
    background: none;
    text-align: right;
    display: block;
    font-size: 16px;
    color: rgb(51, 51, 51);
    font-weight: 500;
}
.edit_view .add_form .el-form-item .el-form-item__content{
    display: flex;
    justify-content: flex-start;
    align-items: center;
    flex-wrap: wrap;
    width: calc(100% - 120px);
}
.edit_view .add_form .el-form-item .el-form-item__content .list_inp{
    height: 36px;
    line-height: 36px;
    border: 1px solid rgb(221, 221, 221);
    padding: 0px 10px;
    width: 100%;
    box-sizing: border-box;
    background: rgb(255, 255, 255);
    font-size: 16px;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_sel{
    line-height: 36px;
    border: 1px solid rgb(221, 221, 221);
    box-sizing: border-box;
    width: calc(100% - 0px);
    padding: 0px 10px;
    border-radius: 0px;
    background: rgb(255, 255, 255);
    font-size: 16px;
}







.edit_view .add_form .el-form-item .el-form-item__content .el-upload--picture-card{
    background-color: rgb(255, 255, 255);
    width: 100px;
    height: 90px;
    line-height: 100px;
    text-align: center;
    border: 1px solid rgb(221, 221, 221);
    border-radius: 0px;
    cursor: pointer;
}

.edit_view .add_form .el-form-item .el-form-item__content .el-upload--picture-card .el-icon{
    font-size: 32px;
    color: #999;
}
.edit_view .add_form .el-form-item .el-form-item__content .el-upload--picture-card .el-icon svg{
    color: #999;
}


.edit_view .add_form .el-form-item .el-form-item__content .img-uploader .el-upload__tip{
    font-size: 15px;
    color: #666;
    margin: 0;
}

.edit_view .add_form .el-form-item .el-form-item__content .el-upload--text .el-upload-dragger{
    background-color: rgb(255, 255, 255);
    border: 1px solid rgb(221, 221, 221);
    border-radius: 0px;
    box-sizing: border-box;
    width: 360px;
    height: 180px;
    text-align: center;
    cursor: pointer;
    overflow: hidden;
}

.edit_view .add_form .el-form-item .el-form-item__content .el-upload--text .el-upload-dragger .el-icon--upload{
    font-size: 67px;
    color: var(--theme50);
    line-height: 50px;
}

.edit_view .add_form .el-form-item .el-form-item__content .upload-demo .el-upload__tip{
    font-size: 15px;
    color: #666;
    margin: 0px 0 0;
    line-height:1;
}

.edit_view .add_form .el-form-item .el-form-item__content .el-upload--text .el-upload-dragger em{
    color: var(--theme);
    font-size: 15px;
}


</style>