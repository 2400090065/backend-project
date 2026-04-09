import json
from urllib.request import Request, urlopen

url = 'http://localhost:8085/api/deliveries'
data = json.dumps({
    'deliveryId': 1,
    'name': 'Test Delivery',
    'date': '2026-04-09',
    'status': 'Pending',
    'address': '123 Main St'
}).encode('utf-8')
req = Request(url, data=data, headers={'Content-Type': 'application/json'})
with urlopen(req) as resp:
    print(resp.status)
    print(resp.read().decode('utf-8'))
