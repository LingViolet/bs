<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="24">
						<el-form-item label="赛事名称" prop="jingsaimingcheng">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.jingsaimingcheng?true:false"
								v-model="form.jingsaimingcheng" 
								placeholder="请选择赛事名称"
								>
								<el-option v-for="(item,index) in jingsaimingchengLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="赛事级别" prop="jingsaidengji">
							<el-input class="list_inp" v-model="form.jingsaidengji" placeholder="赛事级别"
                                type="text"
								:readonly="!isAdd||disabledForm.jingsaidengji?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="项目分类" prop="xiangmufenlei">
							<el-input class="list_inp" v-model="form.xiangmufenlei" placeholder="项目分类"
                                type="text"
								:readonly="!isAdd||disabledForm.xiangmufenlei?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item prop="jingsaitupian"
									  label="赛事图片"
						>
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
					<el-col :span="24">
						<el-form-item label="参赛人数" prop="jingsairenshu">
							<el-input class="list_inp" v-model="form.jingsairenshu" placeholder="参赛人数"
                                type="text"
								:readonly="!isAdd||disabledForm.jingsairenshu?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="赛事时间" prop="jingsaishijian">
							<el-input class="list_inp" v-model="form.jingsaishijian" placeholder="赛事时间"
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
					<el-col :span="24">
						<el-form-item label="学生账号" prop="xueshengzhanghao">
							<el-input class="list_inp" v-model="form.xueshengzhanghao" placeholder="学生账号"
                                type="text"
								:readonly="!isAdd||disabledForm.xueshengzhanghao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="学生姓名" prop="xueshengxingming">
							<el-input class="list_inp" v-model="form.xueshengxingming" placeholder="学生姓名"
                                type="text"
								:readonly="!isAdd||disabledForm.xueshengxingming?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="专业" prop="zhuanye">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.zhuanye?true:false"
								v-model="form.zhuanye" 
								placeholder="请选择专业"
								>
								<el-option v-for="(item,index) in zhuanyeLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="班级" prop="banji">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.banji?true:false"
								v-model="form.banji" 
								placeholder="请选择班级"
								>
								<el-option v-for="(item,index) in banjiLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
						提交
					</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		computed,
		defineEmits
	} from 'vue'
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'baomingxiangmu'
	const formName = '赛事报名'
	//基础信息
	//form表单
	const form = ref({})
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
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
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
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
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

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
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
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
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
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('xueshengzhanghao')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.xueshengzhanghao = json.xueshengzhanghao
				disabledForm.value.xueshengzhanghao = true;
			}
			if(json.hasOwnProperty('xueshengxingming')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.xueshengxingming = json.xueshengxingming
				disabledForm.value.xueshengxingming = true;
			}
			if(json.hasOwnProperty('zhuanye')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.zhuanye = json.zhuanye
				disabledForm.value.zhuanye = true;
			}
			if(json.hasOwnProperty('banji')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.banji = json.banji
				disabledForm.value.banji = true;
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
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save= async ()=>{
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
					crossUserId = user.value.id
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
							}).then(async res=>{
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	//修改跨表数据
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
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
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
		
		.confirm_btn {
		}
		.confirm_btn:hover {
		}
	}
</style>
