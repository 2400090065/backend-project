import json
from urllib.request import Request, urlopen

url = 'http://localhost:3000/api/auth'
user_payload = {
    'action': 'register',
    'email': 'demo@election-monitor.local',
    'password': 'Password123!',
    'name': 'Demo User',
    'role': 'citizen'
}
req = Request(url, data=json.dumps(user_payload).encode('utf-8'), headers={'Content-Type': 'application/json'})
with urlopen(req) as resp:
    print(resp.status)
    print(resp.read().decode('utf-8'))
