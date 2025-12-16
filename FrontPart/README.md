# LMS Application - Learning Management System

Полнофункциональное приложение для управления курсами с MongoDB, Express и React.

## Требования

- Node.js (v14+)
- MongoDB (локально или cloud)
- npm или yarn

## Установка зависимостей

### Backend
```bash
cd backend
npm install
```

### Frontend
```bash
cd frontend
npm install
```

## Конфигурация

### Backend .env файл (`backend/.env`)
```
PORT=3000
MONGODB_URI=mongodb://localhost:27017/lms
NODE_ENV=development
```

Для MongoDB Atlas (облако):
```
MONGODB_URI=mongodb+srv://username:password@cluster.mongodb.net/lms
```

## Запуск приложения

### Вариант 1: Два терминала

**Терминал 1 - Backend:**
```bash
cd backend
npm start          # или npm run dev для режима разработки с nodemon
```

**Терминал 2 - Frontend:**
```bash
cd frontend
npm start
```

### Вариант 2: Одна команда (требует concurrently)

В корневой папке проекта:
```bash
npm run dev
```

## API Endpoints

### Courses CRUD
- `GET /api/courses` - Получить все курсы
- `GET /api/courses/:id` - Получить курс по ID
- `POST /api/courses` - Создать новый курс
- `PUT /api/courses/:id` - Обновить курс
- `DELETE /api/courses/:id` - Удалить курс

### Health Check
- `GET /api/health` - Проверка статуса сервера

## Структура проекта

```
мура/
├── backend/
│   ├── models/          # MongoDB модели
│   │   └── Course.js
│   ├── routes/          # API маршруты
│   │   └── courses.js
│   ├── controllers/     # Бизнес-логика
│   │   └── courseController.js
│   ├── server.js        # Главный файл приложения
│   ├── package.json
│   └── .env             # Переменные окружения
│
└── frontend/
    ├── public/          # Статические файлы
    ├── src/
    │   ├── components/  # React компоненты
    │   │   ├── CourseForm.js
    │   │   ├── CourseList.js
    │   │   ├── CourseForm.css
    │   │   └── CourseList.css
    │   ├── App.js       # Главный компонент
    │   ├── App.css
    │   └── index.js
    └── package.json
```

## Модель Course

```javascript
{
  _id: ObjectId,
  title: String (required),
  description: String (required),
  instructor: String (required),
  duration: Number (hours, required),
  level: String (enum: 'beginner', 'intermediate', 'advanced'),
  category: String (required),
  price: Number (default: 0),
  students: Number (default: 0),
  rating: Number (0-5, default: 0),
  isActive: Boolean (default: true),
  createdAt: Date,
  updatedAt: Date
}
```

## Функциональность

✅ Создание курсов (CREATE)
✅ Просмотр всех курсов (READ)
✅ Редактирование курсов (UPDATE)
✅ Удаление курсов (DELETE)
✅ Валидация данных
✅ Обработка ошибок
✅ Красивый UI с React
✅ Переменные окружения для конфигурации

## Порты

- Backend: 3000
- Frontend: 3000 (через proxy в package.json)

## Технологии

**Backend:**
- Express.js - веб-фреймворк
- MongoDB/Mongoose - база данных
- dotenv - управление переменными окружения
- CORS - кроссдоменные запросы

**Frontend:**
- React - UI библиотека
- Axios - HTTP клиент
- CSS3 - стилизация

## Лицензия

MIT
