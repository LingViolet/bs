	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import xueshengxuefen from '@/views/xueshengxuefen/list'
	import xiangmufenlei from '@/views/xiangmufenlei/list'
	import xuesheng from '@/views/xuesheng/list'
	import jingsaixiangmu from '@/views/jingsaixiangmu/list'
	import jingsaixiangmutongji from '@/views/jingsaixiangmutongji/index'
	import baomingxiangmu from '@/views/baomingxiangmu/list'
	import xueshengchengji from '@/views/xueshengchengji/list'
	import banji from '@/views/banji/list'
	import cuowufankui from '@/views/cuowufankui/list'
	import config from '@/views/config/list'
	import zhuanye from '@/views/zhuanye/list'
	import users from '@/views/users/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
        meta: { title: '登录' },
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
        meta: { title: '首页' },
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: 'home',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true,
                title: '首页'
			}
		}, {
			path: '/updatepassword',
			name: 'updatepassword',
            meta: { title: '修改密码' },
			component: () => import('../views/updatepassword.vue')
		}

		,{
			path: '/usersCenter',
			name: 'usersCenter',
            meta: { title: '管理员个人中心' },
			component: usersCenter
		}
		,{
			path: '/xueshengxuefen',
			name: 'xueshengxuefen',
            meta: { title: '学生学分' },
			component: xueshengxuefen
		}
		,{
			path: '/xiangmufenlei',
			name: 'xiangmufenlei',
            meta: { title: '项目分类' },
			component: xiangmufenlei
		}
		,{
			path: '/xuesheng',
			name: 'xuesheng',
            meta: { title: '学生' },
			component: xuesheng
		}
		,{
			path: '/jingsaixiangmu',
			name: 'jingsaixiangmu',
            meta: { title: '电竞赛事' },
			component: jingsaixiangmu
		}
		,{
			path: '/jingsaixiangmutongji',
			name: 'jingsaixiangmutongji',
            meta: { title: '竞赛报名统计' },
			component: jingsaixiangmutongji
		}
		,{
			path: '/baomingxiangmu',
			name: 'baomingxiangmu',
            meta: { title: '赛事报名' },
			component: baomingxiangmu
		}
		,{
			path: '/xueshengchengji',
			name: 'xueshengchengji',
            meta: { title: '学生成绩' },
			component: xueshengchengji
		}
		,{
			path: '/banji',
			name: 'banji',
            meta: { title: '班级' },
			component: banji
		}
		,{
			path: '/cuowufankui',
			name: 'cuowufankui',
            meta: { title: '错误反馈' },
			component: cuowufankui
		}
		,{
			path: '/config',
			name: 'config',
            meta: { title: '轮播图' },
			component: config
		}
		,{
			path: '/zhuanye',
			name: 'zhuanye',
            meta: { title: '专业' },
			component: zhuanye
		}
		,{
			path: '/users',
			name: 'users',
            meta: { title: '管理员' },
			component: users
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
