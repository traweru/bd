// Простой тестовый сервер для проверки API без Spring Boot
// Запуск: node test-server.js

const http = require('http');
const url = require('url');

// Тестовые данные
const products = [
    {
        id: 1,
        name: 'Reminisce Serve The People T-Shirt',
        price: 19000,
        image: 'https://via.placeholder.com/400x400?text=T-Shirt+1',
        description: 'Черная футболка с красными китайскими иероглифами',
        brand: 'Reminisce',
        category: 'Одежда',
        subcategory: 'Футболки и лонгсливы',
        images: [
            'https://via.placeholder.com/800x800?text=T-Shirt+1+Front',
            'https://via.placeholder.com/800x800?text=T-Shirt+1+Back'
        ]
    },
    {
        id: 2,
        name: 'Reminisce Medieval Longsleeve',
        price: 22000,
        image: 'https://via.placeholder.com/400x400?text=Longsleeve',
        description: 'Темно-серая футболка с длинными рукавами',
        brand: 'Reminisce',
        category: 'Одежда',
        subcategory: 'Футболки и лонгсливы',
        images: [
            'https://via.placeholder.com/800x800?text=Longsleeve+Front',
            'https://via.placeholder.com/800x800?text=Longsleeve+Back'
        ]
    }
];

const server = http.createServer((req, res) => {
    // CORS headers
    res.setHeader('Access-Control-Allow-Origin', '*');
    res.setHeader('Access-Control-Allow-Methods', 'GET, POST, PUT, DELETE, OPTIONS');
    res.setHeader('Access-Control-Allow-Headers', 'Content-Type, Authorization');
    
    if (req.method === 'OPTIONS') {
        res.writeHead(200);
        res.end();
        return;
    }
    
    const parsedUrl = url.parse(req.url, true);
    const path = parsedUrl.pathname;
    
    res.setHeader('Content-Type', 'application/json; charset=utf-8');
    
    // GET /api/products
    if (path === '/api/products' && req.method === 'GET') {
        res.writeHead(200);
        res.end(JSON.stringify(products));
        return;
    }
    
    // GET /api/products/:id
    if (path.startsWith('/api/products/') && req.method === 'GET') {
        const id = parseInt(path.split('/')[3]);
        const product = products.find(p => p.id === id);
        if (product) {
            res.writeHead(200);
            res.end(JSON.stringify(product));
        } else {
            res.writeHead(404);
            res.end(JSON.stringify({ error: 'Product not found' }));
        }
        return;
    }
    
    // POST /api/auth/register
    if (path === '/api/auth/register' && req.method === 'POST') {
        let body = '';
        req.on('data', chunk => { body += chunk.toString(); });
        req.on('end', () => {
            try {
                const data = JSON.parse(body);
                res.writeHead(200);
                res.end(JSON.stringify({
                    token: 'test-token-' + Date.now(),
                    email: data.email,
                    firstName: data.firstName,
                    lastName: data.lastName
                }));
            } catch (e) {
                res.writeHead(400);
                res.end(JSON.stringify({ error: 'Invalid request' }));
            }
        });
        return;
    }
    
    // POST /api/auth/login
    if (path === '/api/auth/login' && req.method === 'POST') {
        let body = '';
        req.on('data', chunk => { body += chunk.toString(); });
        req.on('end', () => {
            try {
                const data = JSON.parse(body);
                res.writeHead(200);
                res.end(JSON.stringify({
                    token: 'test-token-' + Date.now(),
                    email: data.email,
                    firstName: 'Test',
                    lastName: 'User'
                }));
            } catch (e) {
                res.writeHead(401);
                res.end(JSON.stringify({ error: 'Invalid credentials' }));
            }
        });
        return;
    }
    
    // 404
    res.writeHead(404);
    res.end(JSON.stringify({ error: 'Not found' }));
});

const PORT = 8080;
server.listen(PORT, () => {
    console.log(`Тестовый сервер запущен на http://localhost:${PORT}`);
    console.log('Это упрощенная версия для тестирования без Spring Boot');
    console.log('Для полного функционала установите Java 17+ и Maven');
});
