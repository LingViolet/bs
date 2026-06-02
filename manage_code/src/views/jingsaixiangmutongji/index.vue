<template>
	<div class="center_view">
		<div class="stats_header">
			<div>
				<div class="page_title">竞赛项目报名人数统计</div>
				<div class="page_desc">查看每个竞赛项目的报名人数和审核状态分布</div>
			</div>
			<el-button type="primary" :loading="loading" @click="getStats">刷新数据</el-button>
		</div>

		<el-row :gutter="16" class="summary_row">
			<el-col :xs="12" :sm="6">
				<div class="summary_card">
					<div class="summary_label">竞赛项目</div>
					<div class="summary_value">{{ summary.projectCount }}</div>
				</div>
			</el-col>
			<el-col :xs="12" :sm="6">
				<div class="summary_card">
					<div class="summary_label">总报名人数</div>
					<div class="summary_value">{{ summary.totalCount }}</div>
				</div>
			</el-col>
			<el-col :xs="12" :sm="6">
				<div class="summary_card">
					<div class="summary_label">审核通过</div>
					<div class="summary_value success">{{ summary.approvedCount }}</div>
				</div>
			</el-col>
			<el-col :xs="12" :sm="6">
				<div class="summary_card">
					<div class="summary_label">待审核</div>
					<div class="summary_value warning">{{ summary.pendingCount }}</div>
				</div>
			</el-col>
		</el-row>

		<div class="chart_card" v-loading="loading">
			<div ref="chartRef" class="chart_view"></div>
		</div>

		<div class="table_card">
			<el-table :data="statsList" border>
				<el-table-column type="index" label="序号" width="70" />
				<el-table-column prop="jingsaimingcheng" label="竞赛名称" min-width="160" />
				<el-table-column prop="jingsaidengji" label="竞赛等级" min-width="120" />
				<el-table-column prop="xiangmufenlei" label="项目分类" min-width="120" />
				<el-table-column prop="jingsairenshu" label="计划人数" min-width="120" />
				<el-table-column prop="total" label="报名人数" min-width="120" sortable />
				<el-table-column prop="approved" label="审核通过" min-width="120" sortable />
				<el-table-column prop="pending" label="待审核" min-width="120" sortable />
				<el-table-column prop="rejected" label="未通过" min-width="120" sortable />
			</el-table>
		</div>
	</div>
</template>

<script setup>
	import * as echarts from 'echarts'
	import {
		ref,
		nextTick,
		onMounted,
		onBeforeUnmount,
		getCurrentInstance
	} from 'vue'

	const context = getCurrentInstance()?.appContext.config.globalProperties
	const loading = ref(false)
	const chartRef = ref(null)
	const chartInstance = ref(null)
	const statsList = ref([])
	const summary = ref({
		projectCount: 0,
		totalCount: 0,
		approvedCount: 0,
		pendingCount: 0,
		rejectedCount: 0
	})

	const renderChart = () => {
		if (!chartRef.value) {
			return
		}
		if (!chartInstance.value) {
			chartInstance.value = echarts.init(chartRef.value)
		}
		const names = statsList.value.map(item => item.jingsaimingcheng)
		const totals = statsList.value.map(item => item.total || 0)
		const approved = statsList.value.map(item => item.approved || 0)
		const pending = statsList.value.map(item => item.pending || 0)
		const rejected = statsList.value.map(item => item.rejected || 0)

		chartInstance.value.setOption({
			tooltip: {
				trigger: 'axis',
				axisPointer: {
					type: 'shadow'
				}
			},
			legend: {
				top: 0,
				data: ['报名人数', '审核通过', '待审核', '未通过']
			},
			grid: {
				left: 40,
				right: 24,
				top: 60,
				bottom: names.length > 6 ? 90 : 40
			},
			xAxis: {
				type: 'category',
				data: names,
				axisLabel: {
					interval: 0,
					rotate: names.length > 6 ? 35 : 0
				}
			},
			yAxis: {
				type: 'value',
				minInterval: 1,
				name: '人数'
			},
			series: [{
				name: '报名人数',
				type: 'bar',
				data: totals,
				itemStyle: {
					color: '#409eff'
				}
			}, {
				name: '审核通过',
				type: 'bar',
				data: approved,
				itemStyle: {
					color: '#67c23a'
				}
			}, {
				name: '待审核',
				type: 'bar',
				data: pending,
				itemStyle: {
					color: '#e6a23c'
				}
			}, {
				name: '未通过',
				type: 'bar',
				data: rejected,
				itemStyle: {
					color: '#f56c6c'
				}
			}]
		})
	}

	const getStats = () => {
		loading.value = true
		context.$http({
			url: 'jingsaixiangmu/participantStats',
			method: 'get'
		}).then(res => {
			statsList.value = res.data.data || []
			summary.value = res.data.summary || summary.value
			nextTick(renderChart)
		}).finally(() => {
			loading.value = false
		})
	}

	const resizeChart = () => {
		if (chartInstance.value) {
			chartInstance.value.resize()
		}
	}

	onMounted(() => {
		getStats()
		window.addEventListener('resize', resizeChart)
	})

	onBeforeUnmount(() => {
		window.removeEventListener('resize', resizeChart)
		if (chartInstance.value) {
			chartInstance.value.dispose()
		}
	})
</script>

<style lang="scss" scoped>
	.stats_header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 16px;
		padding: 20px;
		background: #fff;
		border-radius: 8px;
	}
	.page_title {
		font-size: 20px;
		font-weight: 600;
		color: #303133;
	}
	.page_desc {
		margin-top: 8px;
		color: #909399;
	}
	.summary_row {
		margin-bottom: 16px;
	}
	.summary_card {
		margin-bottom: 16px;
		padding: 18px 20px;
		background: #fff;
		border-radius: 8px;
		box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
	}
	.summary_label {
		color: #909399;
		font-size: 14px;
	}
	.summary_value {
		margin-top: 10px;
		color: #303133;
		font-size: 28px;
		font-weight: 700;
	}
	.summary_value.success {
		color: #67c23a;
	}
	.summary_value.warning {
		color: #e6a23c;
	}
	.chart_card,
	.table_card {
		padding: 20px;
		background: #fff;
		border-radius: 8px;
	}
	.chart_card {
		margin-bottom: 16px;
	}
	.chart_view {
		width: 100%;
		height: 420px;
	}
</style>
