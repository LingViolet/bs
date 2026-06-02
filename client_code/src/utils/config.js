const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '电竞赛事管理',
					icon: '',
					child:[

						{
							name:'电竞赛事',
                            url:'/index/jingsaixiangmuList'

						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `计算机学院电子竞技赛事系统`
        } 
    }
}
export default config
