export default (yAxisData=[],seriesData=[])=>{
  return  {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    legend: {
      bottom: '0',
      data: ['合同应付金额', '合同已付金额']
    },
    grid: {
      left: 15, 
      right: 15,
      bottom: 30,
      top: 20,
      containLabel: true,
    },
    color: [
      "#41a0ff",
      "#54cb73",
    ],
    xAxis: {
      type: 'value',
      data:[]
    },
    yAxis: {
      type: 'category',
      data:[...yAxisData]
    },
    series: [...seriesData]
  }
}
