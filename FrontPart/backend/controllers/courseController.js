const Course = require('../models/Course');

// GET all courses
exports.getAllCourses = async (req, res) => {
  try {
    const courses = await Course.find();
    res.json(courses);
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
};

// GET single course by ID
exports.getCourseById = async (req, res) => {
  try {
    const course = await Course.findById(req.params.id);
    if (!course) {
      return res.status(404).json({ error: 'Course not found' });
    }
    res.json(course);
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
};

// CREATE new course
exports.createCourse = async (req, res) => {
  try {
    const { title, description, instructor, duration, level, category, price } = req.body;

    if (!title || !description || !instructor || !duration || !category) {
      return res.status(400).json({ error: 'Missing required fields' });
    }

    const course = new Course({
      title,
      description,
      instructor,
      duration,
      level,
      category,
      price,
    });

    const savedCourse = await course.save();
    res.status(201).json(savedCourse);
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
};

// UPDATE course
exports.updateCourse = async (req, res) => {
  try {
    const { title, description, instructor, duration, level, category, price, isActive } = req.body;

    const course = await Course.findByIdAndUpdate(
      req.params.id,
      {
        title,
        description,
        instructor,
        duration,
        level,
        category,
        price,
        isActive,
        updatedAt: Date.now(),
      },
      { new: true, runValidators: true }
    );

    if (!course) {
      return res.status(404).json({ error: 'Course not found' });
    }

    res.json(course);
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
};

// DELETE course
exports.deleteCourse = async (req, res) => {
  try {
    const course = await Course.findByIdAndDelete(req.params.id);

    if (!course) {
      return res.status(404).json({ error: 'Course not found' });
    }

    res.json({ message: 'Course deleted successfully', course });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
};
