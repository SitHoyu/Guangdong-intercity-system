import requests
from bs4 import BeautifulSoup
import re

def clean_data(row):
    # 清理数据
    cleaned_row = []
    for i, cell in enumerate(row):
        text = cell.get_text(strip=True)
        if i == 1:  # 车站列
            # 去掉多余的空格
            text = ''.join(text.split())
        elif i == 3 or i == 4:  # 到达时间和发车时间列
            text = text[0:5]
        elif i == 5:  # 行走时长列
            # 处理行走时长的格式
            match = re.match(r'(\d+)小时?(\d+)?分钟?', text)
            match2 = re.match(r'(\d+)分钟?', text)
            match3 = re.match(r'(\d+)小时?', text)
            if match:
                hours, minutes = match.groups()
                hours = int(hours) if hours else 0
                minutes = int(minutes) if minutes else 0
                text = f"{hours:02}:{minutes:02}"
            elif match2:
                hours = 0
                if len(text) == len("10分钟"):
                    minutes = int(text[0:2])
                else:
                    minutes = int(text[0:1])
                text = f"{hours:02}:{minutes:02}"
            elif match3:
                minutes = 0
                hours = int(text[0:1])
                text = f"{hours:02}:{minutes:02}"
            else:
                text = "00:00"  # 如果没有匹配到，设置默认值
        cleaned_row.append(text)
    return cleaned_row

def fetch__train_table(url):
     response = requests.get(url)
     print(response.status_code)
     if response.status_code == 200:
        soup = BeautifulSoup(response.text, 'html.parser')
        divs = soup.find_all(class_ = 'table-inner')
        # print(divs[0])

        target_table = divs[0].find('table')

        if target_table:
                print("Target Table Found and Cleaned:")
                # 获取所有行
                rows = target_table.find_all('tr')
                for row in rows:
                    cells = row.find_all(['td', 'th'])
                    cleaned_row = clean_data(cells)

                    print(" ".join(cleaned_row))
                print("\n")  # 表格之间空一行
        else:
            print("No table found within the specified <div>.")


if __name__ == '__main__':
    train_numbers = ['c6880', 'c4930', 'K8392']
    for train_number in train_numbers:
        url = "https://www.chalieche.com/" + train_number + ".htm"
        # div_classes = ['wrapper', 'container', 'inner', 'module mod-table', 'bd', 'table-inner']
        fetch__train_table(url)