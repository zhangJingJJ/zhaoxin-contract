export default (yAxisData=[],seriesData=[])=>{
 return  {
    tooltip: {
      trigger: 'axis',
        axisPointer: {
        type: 'shadow'
      }
    },
    grid: {
      left: 15,
        right: 15,
        bottom: 10,
        top: 0,
        containLabel: true,
    },
    color: [
      "#41a0ff",
      "#54cb73",
    ],
      xAxis: {
        padding:5,
        // max: 1000,
        splitLine: {
          show: true,
          lineStyle: {
            color: '#A1A7B3',
            type: 'dashed'
          }
        },
    type: 'value',
      data:[]
  },
    yAxis: {
      type: 'category',
      padding:15,
        data:yAxisData
    },
    series: [
      seriesData
    ]
  }
}
