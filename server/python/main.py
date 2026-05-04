from flask import Flask, request

app = Flask(__name__)


# 定义接口，只接收 POST 请求
@app.route('/api/crash', methods=['POST'])
def receive_crash():
    # ACRA 默认传过来的是 JSON 格式的数据
    crash_data = request.get_json()
    print("====== 收到新的崩溃报告 ======")
    print(crash_data)
    return "Success", 200


if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)