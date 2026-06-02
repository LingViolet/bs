<template>
	<div class="home_view">
		<section class="hero_card">
			<div class="hero_content">
				<div class="hero_tag">管理员工作台</div>
				<h1>欢迎使用 {{ projectName }}</h1>
				<p>集中管理电竞赛事、报名审核、学生成绩与学分认定，快速掌握系统运行情况。</p>
				<div class="hero_actions">
					<el-button type="primary" size="large" @click="goPage('/jingsaixiangmu')">赛事管理</el-button>
					<el-button size="large" @click="goPage('/baomingxiangmu')">报名审核</el-button>
					<el-button size="large" @click="goPage('/jingsaixiangmutongji')">数据统计</el-button>
				</div>
			</div>
			<div class="hero_panel">
				<div class="panel_title">今日概览</div>
				<div class="panel_num">{{ overview.totalApply }}</div>
				<div class="panel_desc">累计报名记录</div>
				<div class="panel_progress">
					<div class="panel_progress_inner" :style="{ width: approvalRate + '%' }"></div>
				</div>
				<div class="panel_meta">审核通过率 {{ approvalRate }}%</div>
			</div>
		</section>

		<section class="stats_grid">
			<div class="stat_card" v-for="item in statCards" :key="item.title">
				<div class="stat_icon" :class="item.className">
					<el-icon>
						<component :is="item.icon" />
					</el-icon>
				</div>
				<div>
					<div class="stat_title">{{ item.title }}</div>
					<div class="stat_value">{{ item.value }}</div>
					<div class="stat_sub">{{ item.sub }}</div>
				</div>
			</div>
		</section>

		<section class="content_grid">
			<div class="chart_card">
				<div class="section_head">
					<div>
						<h2>赛事报名热度</h2>
						<p>按竞赛项目统计报名人数</p>
					</div>
					<el-button text type="primary" @click="goPage('/jingsaixiangmutongji')">查看详情</el-button>
				</div>
				<div ref="barChartRef" class="chart_box"></div>
			</div>
			<div class="chart_card">
				<div class="section_head">
					<div>
						<h2>项目分类分布</h2>
						<p>按赛事项目分类聚合</p>
					</div>
				</div>
				<div ref="pieChartRef" class="chart_box"></div>
			</div>
		</section>

		<section class="bottom_grid">
			<div class="work_card">
				<div class="section_head">
					<div>
						<h2>快捷操作</h2>
						<p>常用管理入口</p>
					</div>
				</div>
				<div class="quick_list">
					<div class="quick_item" v-for="item in quickLinks" :key="item.path" @click="goPage(item.path)">
						<div class="quick_icon" :class="item.className">
							<el-icon>
								<component :is="item.icon" />
							</el-icon>
						</div>
						<div>
							<div class="quick_title">{{ item.title }}</div>
							<div class="quick_desc">{{ item.desc }}</div>
						</div>
					</div>
				</div>
			</div>
			<div class="work_card">
				<div class="section_head">
					<div>
						<h2>审核待办</h2>
						<p>需要管理员及时处理的内容</p>
					</div>
				</div>
				<div class="todo_list">
					<div class="todo_item">
						<span>赛事报名待审核</span>
						<strong>{{ overview.pendingApply }}</strong>
					</div>
					<div class="todo_item">
						<span>学生学分待审核</span>
						<strong>{{ overview.pendingCredit }}</strong>
					</div>
					<div class="todo_item">
						<span>学生成绩待审核</span>
						<strong>{{ overview.pendingScore }}</strong>
					</div>
				</div>
			</div>
		</section>

		<div class="loading_mask" v-if="loading">数据加载中...</div>
	</div>
</template>

<script setup>
	import {
		ref,
		nextTick,
		computed,
		onMounted,
		onBeforeUnmount,
		getCurrentInstance
	} from 'vue'

	const context = getCurrentInstance()?.appContext.config.globalProperties
	const projectName = context.$project.projectName
	const loading = ref(false)
	const barChartRef = ref(null)
	const pieChartRef = ref(null)
	const barChart = ref(null)
	const pieChart = ref(null)
	const overview = ref({
		projectCount: 0,
		totalApply: 0,
		approvedApply: 0,
		pendingApply: 0,
		pendingCredit: 0,
		pendingScore: 0,
		studentCount: 0
	})
	const projectStats = ref([])

	const statCards = computed(() => [{
		title: '竞赛项目',
		value: overview.value.projectCount,
		sub: '已发布项目总数',
		icon: 'Trophy',
		className: 'blue'
	}, {
		title: '赛事报名',
		value: overview.value.totalApply,
		sub: '累计报名记录',
		icon: 'Tickets',
		className: 'purple'
	}, {
		title: '审核通过',
		value: overview.value.approvedApply,
		sub: '报名审核通过人数',
		icon: 'CircleCheck',
		className: 'green'
	}, {
		title: '学生用户',
		value: overview.value.studentCount,
		sub: '系统学生账号数量',
		icon: 'UserFilled',
		className: 'orange'
	}])

	const quickLinks = [{
		title: '发布竞赛',
		desc: '维护赛事项目与规则',
		path: '/jingsaixiangmu',
		icon: 'Trophy',
		className: 'blue'
	}, {
		title: '报名审核',
		desc: '处理学生报名申请',
		path: '/baomingxiangmu',
		icon: 'Checked',
		className: 'green'
	}, {
		title: '成绩管理',
		desc: '录入赛事成绩与奖项',
		path: '/xueshengchengji',
		icon: 'Medal',
		className: 'purple'
	}, {
		title: '学分认定',
		desc: '管理赛事学分审核',
		path: '/xueshengxuefen',
		icon: 'Notebook',
		className: 'orange'
	}]

	const approvalRate = computed(() => {
		if (!overview.value.totalApply) {
			return 0
		}
		return Math.round((overview.value.approvedApply / overview.value.totalApply) * 100)
	})

	const goPage = (path) => {
		context.$router.push(path)
	}

	const fetchTotal = (url, params = {}) => {
		return context.$http({
			url,
			method: 'get',
			params: {
				page: 1,
				limit: 1,
				...params
			}
		}).then(res => Number(res.data.data.total || 0)).catch(() => 0)
	}

	const getHomeData = async () => {
		loading.value = true
		const [projectCount, totalApply, approvedApply, pendingApply, pendingCredit, pendingScore, studentCount, statsRes] = await Promise.all([
			fetchTotal('jingsaixiangmu/page'),
			fetchTotal('baomingxiangmu/page'),
			fetchTotal('baomingxiangmu/page', { sfsh: '是' }),
			fetchTotal('baomingxiangmu/page', { sfsh: '待审核' }),
			fetchTotal('xueshengxuefen/page', { sfsh: '待审核' }),
			fetchTotal('xueshengchengji/page', { sfsh: '待审核' }),
			fetchTotal('xuesheng/page'),
			context.$http({
				url: 'jingsaixiangmu/participantStats',
				method: 'get'
			}).catch(() => ({ data: { data: [] } }))
		])

		overview.value = {
			projectCount,
			totalApply,
			approvedApply,
			pendingApply,
			pendingCredit,
			pendingScore,
			studentCount
		}
		projectStats.value = statsRes.data.data || []
		loading.value = false
		nextTick(renderCharts)
	}

	const renderCharts = () => {
		renderBarChart()
		renderPieChart()
	}

	const renderBarChart = () => {
		if (!barChartRef.value) {
			return
		}
		if (!barChart.value) {
			barChart.value = context.$echarts.init(barChartRef.value)
		}
		const data = projectStats.value.slice().sort((a, b) => (b.total || 0) - (a.total || 0)).slice(0, 8)
		barChart.value.setOption({
			tooltip: { trigger: 'axis' },
			grid: { left: 36, right: 20, top: 24, bottom: 72 },
			xAxis: {
				type: 'category',
				data: data.map(item => item.jingsaimingcheng),
				axisLabel: { rotate: 35, color: '#6b7280' }
			},
			yAxis: {
				type: 'value',
				minInterval: 1,
				axisLabel: { color: '#6b7280' },
				splitLine: { lineStyle: { color: '#eef2f7' } }
			},
			series: [{
				name: '报名人数',
				type: 'bar',
				barWidth: 22,
				data: data.map(item => item.total || 0),
				itemStyle: {
					borderRadius: [8, 8, 0, 0],
					color: new context.$echarts.graphic.LinearGradient(0, 0, 0, 1, [{
						offset: 0,
						color: '#4f8cff'
					}, {
						offset: 1,
						color: '#7c3aed'
					}])
				}
			}]
		})
	}

	const renderPieChart = () => {
		if (!pieChartRef.value) {
			return
		}
		if (!pieChart.value) {
			pieChart.value = context.$echarts.init(pieChartRef.value)
		}
		const categoryMap = {}
		projectStats.value.forEach(item => {
			const key = item.xiangmufenlei || '未分类'
			categoryMap[key] = (categoryMap[key] || 0) + (item.total || 0)
		})
		const data = Object.keys(categoryMap).map(key => ({
			name: key,
			value: categoryMap[key]
		}))
		pieChart.value.setOption({
			tooltip: { trigger: 'item' },
			legend: {
				bottom: 0,
				icon: 'circle',
				textStyle: { color: '#6b7280' }
			},
			color: ['#4f8cff', '#7c3aed', '#22c55e', '#f59e0b', '#ef4444', '#06b6d4'],
			series: [{
				name: '报名人数',
				type: 'pie',
				radius: ['45%', '68%'],
				center: ['50%', '43%'],
				avoidLabelOverlap: true,
				label: {
					formatter: '{b}\n{c}人'
				},
				data
			}]
		})
	}

	const resizeCharts = () => {
		barChart.value && barChart.value.resize()
		pieChart.value && pieChart.value.resize()
	}

	onMounted(() => {
		getHomeData()
		window.addEventListener('resize', resizeCharts)
	})

	onBeforeUnmount(() => {
		window.removeEventListener('resize', resizeCharts)
		barChart.value && barChart.value.dispose()
		pieChart.value && pieChart.value.dispose()
	})
</script>

<style lang="scss" scoped>
	.home_view {
		position: relative;
		min-height: 100vh;
		padding: 24px;
		background:
			radial-gradient(circle at 12% 10%, rgba(79, 140, 255, 0.16), transparent 28%),
			radial-gradient(circle at 90% 0%, rgba(124, 58, 237, 0.14), transparent 26%),
			linear-gradient(135deg, #f6f8ff 0%, #eef3ff 45%, #f8fafc 100%);
	}
	.hero_card {
		display: flex;
		justify-content: space-between;
		gap: 28px;
		padding: 34px;
		margin-bottom: 22px;
		border-radius: 24px;
		background:
			linear-gradient(135deg, rgba(17, 24, 39, 0.9), rgba(37, 99, 235, 0.82)),
			url('http://clfile.zggen.cn/20240915/2ba09c686491481982bda72452d5ca8f.webp') center / cover;
		box-shadow: 0 20px 45px rgba(37, 99, 235, 0.22);
		color: #fff;
		overflow: hidden;
	}
	.hero_content {
		max-width: 720px;
	}
	.hero_tag {
		display: inline-flex;
		padding: 6px 14px;
		margin-bottom: 16px;
		border-radius: 999px;
		background: rgba(255, 255, 255, 0.14);
		font-size: 14px;
	}
	.hero_card h1 {
		margin: 0;
		font-size: 34px;
		line-height: 1.3;
	}
	.hero_card p {
		max-width: 620px;
		margin: 14px 0 0;
		color: rgba(255, 255, 255, 0.78);
		font-size: 16px;
		line-height: 1.8;
	}
	.hero_actions {
		display: flex;
		gap: 12px;
		flex-wrap: wrap;
		margin-top: 28px;
	}
	.hero_panel {
		width: 260px;
		min-width: 240px;
		padding: 24px;
		border: 1px solid rgba(255, 255, 255, 0.2);
		border-radius: 20px;
		background: rgba(255, 255, 255, 0.12);
		backdrop-filter: blur(8px);
	}
	.panel_title,
	.panel_desc,
	.panel_meta {
		color: rgba(255, 255, 255, 0.76);
	}
	.panel_num {
		margin-top: 16px;
		font-size: 44px;
		font-weight: 700;
	}
	.panel_progress {
		height: 8px;
		margin: 20px 0 10px;
		overflow: hidden;
		border-radius: 999px;
		background: rgba(255, 255, 255, 0.18);
	}
	.panel_progress_inner {
		height: 100%;
		border-radius: inherit;
		background: linear-gradient(90deg, #67e8f9, #a7f3d0);
	}
	.stats_grid {
		display: grid;
		grid-template-columns: repeat(4, minmax(0, 1fr));
		gap: 16px;
		margin-bottom: 22px;
	}
	.stat_card,
	.chart_card,
	.work_card {
		border: 1px solid rgba(226, 232, 240, 0.9);
		border-radius: 20px;
		background: rgba(255, 255, 255, 0.92);
		box-shadow: 0 14px 35px rgba(15, 23, 42, 0.08);
	}
	.stat_card {
		display: flex;
		align-items: center;
		gap: 16px;
		padding: 20px;
	}
	.stat_icon,
	.quick_icon {
		display: flex;
		align-items: center;
		justify-content: center;
		width: 52px;
		height: 52px;
		border-radius: 16px;
		font-size: 24px;
	}
	.blue {
		color: #2563eb;
		background: #dbeafe;
	}
	.purple {
		color: #7c3aed;
		background: #ede9fe;
	}
	.green {
		color: #16a34a;
		background: #dcfce7;
	}
	.orange {
		color: #ea580c;
		background: #ffedd5;
	}
	.stat_title,
	.quick_desc,
	.todo_item span,
	.section_head p {
		color: #64748b;
	}
	.stat_value {
		margin-top: 4px;
		color: #0f172a;
		font-size: 28px;
		font-weight: 700;
	}
	.stat_sub {
		margin-top: 4px;
		color: #94a3b8;
		font-size: 13px;
	}
	.content_grid,
	.bottom_grid {
		display: grid;
		grid-template-columns: minmax(0, 1.35fr) minmax(0, 1fr);
		gap: 18px;
		margin-bottom: 18px;
	}
	.chart_card,
	.work_card {
		padding: 22px;
	}
	.section_head {
		display: flex;
		align-items: flex-start;
		justify-content: space-between;
		gap: 16px;
		margin-bottom: 14px;
	}
	.section_head h2 {
		margin: 0 0 6px;
		color: #0f172a;
		font-size: 20px;
	}
	.section_head p {
		margin: 0;
	}
	.chart_box {
		width: 100%;
		height: 320px;
	}
	.quick_list {
		display: grid;
		grid-template-columns: repeat(2, minmax(0, 1fr));
		gap: 14px;
	}
	.quick_item {
		display: flex;
		gap: 14px;
		align-items: center;
		padding: 16px;
		border: 1px solid #e2e8f0;
		border-radius: 16px;
		cursor: pointer;
		transition: all 0.2s ease;
	}
	.quick_item:hover {
		transform: translateY(-3px);
		border-color: #bfdbfe;
		box-shadow: 0 10px 25px rgba(37, 99, 235, 0.12);
	}
	.quick_title {
		margin-bottom: 6px;
		color: #0f172a;
		font-weight: 600;
	}
	.todo_list {
		display: grid;
		gap: 14px;
	}
	.todo_item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 18px;
		border-radius: 16px;
		background: #f8fafc;
	}
	.todo_item strong {
		color: #2563eb;
		font-size: 24px;
	}
	.loading_mask {
		position: fixed;
		right: 26px;
		bottom: 24px;
		padding: 10px 16px;
		border-radius: 999px;
		background: rgba(15, 23, 42, 0.84);
		color: #fff;
		font-size: 13px;
	}
	@media (max-width: 1200px) {
		.stats_grid {
			grid-template-columns: repeat(2, minmax(0, 1fr));
		}
		.content_grid,
		.bottom_grid {
			grid-template-columns: 1fr;
		}
	}
	@media (max-width: 768px) {
		.home_view {
			padding: 16px;
		}
		.hero_card {
			flex-direction: column;
			padding: 24px;
		}
		.hero_panel {
			width: auto;
		}
		.stats_grid,
		.quick_list {
			grid-template-columns: 1fr;
		}
	}
</style>
