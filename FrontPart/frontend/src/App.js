import React, { useState, useEffect } from 'react';
import axios from 'axios';
import CourseForm from './components/CourseForm';
import CourseList from './components/CourseList';
import './App.css';

function App() {
  const [courses, setCourses] = useState([]);
  const [selectedCourse, setSelectedCourse] = useState(null);
  const [isFormVisible, setIsFormVisible] = useState(false);

  const API_URL = 'http://localhost:3000/api/courses';

  // Fetch all courses
  const fetchCourses = async () => {
    try {
      const response = await axios.get(API_URL);
      setCourses(response.data);
    } catch (error) {
      console.error('Error fetching courses:', error);
    }
  };

  useEffect(() => {
    fetchCourses();
  }, []);

  // Create new course
  const handleAddCourse = async (courseData) => {
    try {
      const response = await axios.post(API_URL, courseData);
      setCourses([...courses, response.data]);
      setIsFormVisible(false);
      alert('Course created successfully!');
    } catch (error) {
      console.error('Error creating course:', error);
      alert('Error creating course');
    }
  };

  // Update course
  const handleUpdateCourse = async (courseData) => {
    try {
      const response = await axios.put(`${API_URL}/${selectedCourse._id}`, courseData);
      setCourses(courses.map(course => course._id === selectedCourse._id ? response.data : course));
      setSelectedCourse(null);
      setIsFormVisible(false);
      alert('Course updated successfully!');
    } catch (error) {
      console.error('Error updating course:', error);
      alert('Error updating course');
    }
  };

  // Delete course
  const handleDeleteCourse = async (courseId) => {
    if (window.confirm('Are you sure you want to delete this course?')) {
      try {
        await axios.delete(`${API_URL}/${courseId}`);
        setCourses(courses.filter(course => course._id !== courseId));
        alert('Course deleted successfully!');
      } catch (error) {
        console.error('Error deleting course:', error);
        alert('Error deleting course');
      }
    }
  };

  // Edit course
  const handleEditCourse = (course) => {
    setSelectedCourse(course);
    setIsFormVisible(true);
  };

  // Cancel form
  const handleCancelForm = () => {
    setSelectedCourse(null);
    setIsFormVisible(false);
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>📚 LMS - Learning Management System</h1>
        <button 
          className="btn-primary" 
          onClick={() => setIsFormVisible(!isFormVisible)}
        >
          {isFormVisible ? 'Cancel' : '+ Add New Course'}
        </button>
      </header>

      <main className="App-main">
        {isFormVisible && (
          <CourseForm
            onSubmit={selectedCourse ? handleUpdateCourse : handleAddCourse}
            initialData={selectedCourse}
            onCancel={handleCancelForm}
          />
        )}
        
        <CourseList
          courses={courses}
          onEdit={handleEditCourse}
          onDelete={handleDeleteCourse}
        />
      </main>
    </div>
  );
}

export default App;
