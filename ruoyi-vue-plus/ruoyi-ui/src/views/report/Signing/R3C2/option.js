export default (seriesName="收款合同签约数",seriesData=[],xAxisData=[])=>{
  return  {
    backgroundColor: '#fff',
    title: {
      // text: `{a|分部毛利增速图}`,
      textStyle: {
        rich: {
          a: {
            fontSize: 16,
            fontWeight: 600,
          },
        },
      },
      top: '2%',
      left: '2%',
    },
    legend: {
      data: [name],
      textStyle: {
        align: 'right',
      },
      top: '2%',
      right: '2%',
    },

    tooltip: {
      trigger: 'axis',
    },

    grid: {
      top: '18%',
      left: '8%',
      right: '3%',
      bottom: '10%',
    },
    xAxis: [
      {
        type: 'category',
        axisLine: {
          show: true,
        },
        splitArea: {
          // show: true,
          color: '#f00',
          lineStyle: {
            color: '#f00',
          },
        },
        splitLine: {
          show: false,
        },
        axisLabel: {
          margin: 10,
        },
        boundaryGap: false,
        data: xAxisData,
      },
    ],

    yAxis: [
      {
        type: 'value',
        // min: 0,
        // max: 140,
        splitNumber: 4,
        splitLine: {
          show: true,
          lineStyle: {
            color: '#A1A7B3',
            type: 'dashed'
          },
        },
        axisLine: {
          show: false,
        },
        axisLabel: {
          show: true,
          margin: 20,
          formatter: '{value}',
        },
        axisTick: {
          show: false,
        },
      },
    ],
    series: [
      {
        name: seriesName,
        type: 'line',
        smooth: true, //是否平滑
        showAllSymbol: true,
        symbol: 'circle',
        symbolSize: 12,
        lineStyle: {
          normal: {
            color: '#7AA1FF',
          },
        },
        itemStyle: {
          color: '#7AA1FF',
          borderWidth: 3,
          borderColor: '#f3f3f3',
        },
        data: seriesData,
      }

    ],
  };


}
