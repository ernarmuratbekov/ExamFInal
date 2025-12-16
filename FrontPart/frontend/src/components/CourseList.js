import React from 'react';
import './CourseList.css';

function CourseList({ courses, onEdit, onDelete }) {
  if (courses.length === 0) {
    return (
      <div className="empty-state">
        <p>No courses available. Create one to get started!</p>
      </div>
    );
  }

  return (
    <div className="courses-container">
      <h2>Available Courses ({courses.length})</h2>
      <div className="courses-grid">
        {courses.map(course => (
          <div key={course._id} className="course-card">
            <div className="course-header">
              <h3>{course.title}</h3>
              <span className={`level ${course.level}`}>{course.level}</span>
            </div>

            <p className="description">{course.description}</p>

            <div className="course-meta">
              <div className="meta-item">
                <span className="label">Instructor:</span>
                <span>{course.instructor}</span>
              </div>
              <div className="meta-item">
                <span className="label">Duration:</span>
                <span>{course.duration} hours</span>
              </div>
              <div className="meta-item">
                <span className="label">Category:</span>
                <span>{course.category}</span>
              </div>
              <div className="meta-item">
                <span className="label">Price:</span>
                <span className="price">${course.price}</span>
              </div>
              <div className="meta-item">
                <span className="label">Students:</span>
                <span>{course.students}</span>
              </div>
              <div className="meta-item">
                <span className="label">Rating:</span>
                <span>⭐ {course.rating.toFixed(1)}/5</span>
              </div>
            </div>

            <div className="course-actions">
              <button
                className="btn-edit"
                onClick={() => onEdit(course)}
              >
                Edit
              </button>
              <button
                className="btn-delete"
                onClick={() => onDelete(course._id)}
              >
                Delete
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

export default CourseList;
