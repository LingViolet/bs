import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import xueshengList from '@/views/pages/xuesheng/list'
import xueshengDetail from '@/views/pages/xuesheng/formModel'
import xueshengAdd from '@/views/pages/xuesheng/formAdd'
import xueshengRegister from '@/views/pages/xuesheng/register'
import xueshengCenter from '@/views/pages/xuesheng/center'
import xiangmufenleiList from '@/views/pages/xiangmufenlei/list'
import xiangmufenleiDetail from '@/views/pages/xiangmufenlei/formModel'
import xiangmufenleiAdd from '@/views/pages/xiangmufenlei/formAdd'
import jingsaixiangmuList from '@/views/pages/jingsaixiangmu/list'
import jingsaixiangmuDetail from '@/views/pages/jingsaixiangmu/formModel'
import jingsaixiangmuAdd from '@/views/pages/jingsaixiangmu/formAdd'
import baomingxiangmuList from '@/views/pages/baomingxiangmu/list'
import baomingxiangmuDetail from '@/views/pages/baomingxiangmu/formModel'
import baomingxiangmuAdd from '@/views/pages/baomingxiangmu/formAdd'
import xueshengchengjiList from '@/views/pages/xueshengchengji/list'
import xueshengchengjiDetail from '@/views/pages/xueshengchengji/formModel'
import xueshengchengjiAdd from '@/views/pages/xueshengchengji/formAdd'
import cuowufankuiList from '@/views/pages/cuowufankui/list'
import cuowufankuiDetail from '@/views/pages/cuowufankui/formModel'
import cuowufankuiAdd from '@/views/pages/cuowufankui/formAdd'
import banjiList from '@/views/pages/banji/list'
import banjiDetail from '@/views/pages/banji/formModel'
import banjiAdd from '@/views/pages/banji/formAdd'
import zhuanyeList from '@/views/pages/zhuanye/list'
import zhuanyeDetail from '@/views/pages/zhuanye/formModel'
import zhuanyeAdd from '@/views/pages/zhuanye/formAdd'
import xueshengxuefenList from '@/views/pages/xueshengxuefen/list'
import xueshengxuefenDetail from '@/views/pages/xueshengxuefen/formModel'
import xueshengxuefenAdd from '@/views/pages/xueshengxuefen/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'xueshengList',
			component: xueshengList
		}, {
			path: 'xueshengDetail',
			component: xueshengDetail
		}, {
			path: 'xueshengAdd',
			component: xueshengAdd
		}
		, {
			path: 'xueshengCenter',
			component: xueshengCenter
		}
		, {
			path: 'xiangmufenleiList',
			component: xiangmufenleiList
		}, {
			path: 'xiangmufenleiDetail',
			component: xiangmufenleiDetail
		}, {
			path: 'xiangmufenleiAdd',
			component: xiangmufenleiAdd
		}
		, {
			path: 'jingsaixiangmuList',
			component: jingsaixiangmuList
		}, {
			path: 'jingsaixiangmuDetail',
			component: jingsaixiangmuDetail
		}, {
			path: 'jingsaixiangmuAdd',
			component: jingsaixiangmuAdd
		}
		, {
			path: 'baomingxiangmuList',
			component: baomingxiangmuList
		}, {
			path: 'baomingxiangmuDetail',
			component: baomingxiangmuDetail
		}, {
			path: 'baomingxiangmuAdd',
			component: baomingxiangmuAdd
		}
		, {
			path: 'xueshengchengjiList',
			component: xueshengchengjiList
		}, {
			path: 'xueshengchengjiDetail',
			component: xueshengchengjiDetail
		}, {
			path: 'xueshengchengjiAdd',
			component: xueshengchengjiAdd
		}
		, {
			path: 'cuowufankuiList',
			component: cuowufankuiList
		}, {
			path: 'cuowufankuiDetail',
			component: cuowufankuiDetail
		}, {
			path: 'cuowufankuiAdd',
			component: cuowufankuiAdd
		}
		, {
			path: 'banjiList',
			component: banjiList
		}, {
			path: 'banjiDetail',
			component: banjiDetail
		}, {
			path: 'banjiAdd',
			component: banjiAdd
		}
		, {
			path: 'zhuanyeList',
			component: zhuanyeList
		}, {
			path: 'zhuanyeDetail',
			component: zhuanyeDetail
		}, {
			path: 'zhuanyeAdd',
			component: zhuanyeAdd
		}
		, {
			path: 'xueshengxuefenList',
			component: xueshengxuefenList
		}, {
			path: 'xueshengxuefenDetail',
			component: xueshengxuefenDetail
		}, {
			path: 'xueshengxuefenAdd',
			component: xueshengxuefenAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/xueshengRegister',
		component: xueshengRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
