package com.softech.jobs_ui.data

import com.softech.jobapplications.R

data class Job(
    val title: String,
    val timePosted: String,
    val category: String,
    val description: String,
    val image: Int, // Image resource ID
    val courseLinks: List<String>, // List of course links for learning
    val courseDescriptions: List<String> // Corresponding descriptions for each course
)


val jobList = listOf(
    Job(
        title = "AI Engineer",
        timePosted = "1 day ago",
        category = "Artificial Intelligence",
        description = "Hiring AI engineers with hands-on experience in deep learning and generative AI.",
        image = R.drawable.machine_learning,
        courseLinks = listOf(
            "https://www.coursera.org/specializations/deep-learning",
            "https://huggingface.co/transformers",
            "https://developers.google.com/machine-learning",
            "https://fast.ai/",
            "https://www.udacity.com/course/ai-programming-python-nanodegree--nd089"
        ),
        courseDescriptions = listOf(
            "Deep Learning Specialization by Andrew Ng.",
            "Learn Transformers & NLP with Hugging Face.",
            "Google’s machine learning courses.",
            "Fast.ai’s practical AI courses.",
            "Udacity’s AI Programming Nanodegree."
        )
    ),
    Job(
        title = "Cloud Engineer",
        timePosted = "3 days ago",
        category = "Cloud Computing",
        description = "Hiring cloud engineers skilled in AWS, Google Cloud, and Azure.",
        image = R.drawable.data_analyst,
        courseLinks = listOf(
            "https://aws.amazon.com/training/",
            "https://learn.microsoft.com/en-us/training/azure/",
            "https://cloud.google.com/training",
            "https://www.udemy.com/course/google-cloud-certification/",
            "https://www.coursera.org/specializations/cloud-computing"
        ),
        courseDescriptions = listOf(
            "Official AWS cloud training & certification.",
            "Microsoft Azure learning path.",
            "Google Cloud training & resources.",
            "Udemy’s Google Cloud certification course.",
            "Coursera Cloud Computing specialization."
        )
    ),
    Job(
        title = "AR/VR Developer",
        timePosted = "5 days ago",
        category = "Immersive Tech",
        description = "Looking for AR/VR developer experienced with Unity, Unreal Engine, and ARCore.",
        image = R.drawable.graphic_designer,
        courseLinks = listOf(
            "https://learn.unity.com/",
            "https://www.unrealengine.com/en-US/learn",
            "https://developers.google.com/ar",
            "https://developer.oculus.com/",
            "https://www.udemy.com/course/augmented-reality-course/"
        ),
        courseDescriptions = listOf(
            "Unity Learn: Build AR/VR applications.",
            "Unreal Engine learning portal.",
            "Google ARCore developer resources.",
            "Meta (Oculus) developer documentation.",
            "Udemy’s AR/VR development course."
        )
    ),
    Job(
        title = "DevOps Engineer",
        timePosted = "1 week ago",
        category = "Software Development",
        description = "Hiring DevOps engineers experienced with CI/CD pipelines, Docker, and Kubernetes.",
        image = R.drawable.programmer,
        courseLinks = listOf(
            "https://www.udemy.com/course/learn-devops/",
            "https://kubernetes.io/training/",
            "https://docs.docker.com/get-started/",
            "https://www.coursera.org/specializations/devops",
            "https://www.edx.org/learn/devops"
        ),
        courseDescriptions = listOf(
            "Learn DevOps fundamentals on Udemy.",
            "Kubernetes training and certification.",
            "Docker official getting started guide.",
            "DevOps specialization on Coursera.",
            "DevOps courses on edX."
        )
    ),
    Job(
        title = "Product Manager",
        timePosted = "2 weeks ago",
        category = "Management",
        description = "Looking for product managers with strong tech and business strategy skills.",
        image = R.drawable.marketing,
        courseLinks = listOf(
            "https://www.coursera.org/specializations/product-management",
            "https://www.udemy.com/course/product-management-101/",
            "https://www.productschool.com/",
            "https://www.edx.org/learn/product-management",
            "https://www.reforge.com/programs"
        ),
        courseDescriptions = listOf(
            "Coursera Product Management specialization.",
            "Udemy’s Product Management 101 course.",
            "Product School training & certifications.",
            "Product Management courses on edX.",
            "Reforge advanced PM programs."
        )
    ),
    Job(
        title = "Cybersecurity Specialist",
        timePosted = "3 hours ago",
        category = "IT Security",
        description = "Hiring cybersecurity professionals to safeguard enterprise systems.",
        image = R.drawable.cyber_security,
        courseLinks = listOf(
            "https://www.coursera.org/professional-certificates/google-cybersecurity",
            "https://www.sans.org/cyber-security-courses/",
            "https://www.udemy.com/course/cyber-security-certification/",
            "https://www.cisco.com/c/en/us/training-events/training-certifications/exams/current-list/security.html",
            "https://www.pluralsight.com/paths/cyber-security"
        ),
        courseDescriptions = listOf(
            "Google’s Cybersecurity certification program.",
            "SANS Institute Cybersecurity training.",
            "Udemy Cyber Security Certification course.",
            "Cisco’s Security certifications (CCNA/CCNP Security).",
            "Pluralsight cybersecurity learning path."
        )
    ),
    Job(
        title = "Android Developer",
        timePosted = "2 hours ago",
        category = "Software Development",
        description = "Looking for an Android developer Jobs with Jetpack Compose experience? Here are the best place to learn your skills to get you your job.",
        image = R.drawable.software_developer,
        courseLinks = listOf(
            "https://developer.android.com/courses/",
            "https://www.udemy.com/course/android-jetpack-compose",
            "https://www.codecademy.com/learn/learn-the-basics-of-android",
            "https://www.javatpoint.com/android-tutorial",
            "https://www.geeksforgeeks.org/android-tutorial/"
        ),
        courseDescriptions = listOf(
            "Official Android development courses by Google.",
            "Learn Jetpack Compose to build modern Android apps.",
            "Get started developing Android Apps with code academy. Get to know the Android programming skills.",
            "Javapoint android Studio tutorial covers basic and advanced concepts of android technology. ",
            "GeeksforGeeks android Tutorial is designed to take you from zero to hero level."
        )
    ),
    Job(
        title = "UI/UX Designer",
        timePosted = "1 day ago",
        category = "Design",
        description = "Seeking a UI/UX designer to create modern mobile app designs.",
        image = R.drawable.designer,
        courseLinks = listOf(
            "https://www.coursera.org/specializations/ui-ux-design",
            "https://www.udemy.com/course/figma-web-design",
            "https://www.codecademy.com/learn/intro-to-ui-ux",
            "https://www.learnui.design/",
            "https://careerfoundry.com/en/courses/become-a-ui-designer/"
        ),
        courseDescriptions = listOf(
            "Become a UI/UX designer with Coursera's specialization.",
            "Master Figma and create stunning web and app designs.",
            "Code Academy: Introduction to UI and UX Design",
            "Learn UI Design: The Complete Online Video Course & Resource Library",
            "UI Design Program: Develop the skills of a UI designer"
        )
    ),
    Job(
        title = "Data Analyst",
        timePosted = "3 days ago",
        category = "Data Science",
        description = "Analyze business data and provide insights.",
        image = R.drawable.interface_design,
        courseLinks = listOf(
            "https://www.datacamp.com/tracks/data-analyst",
            "https://www.coursera.org/specializations/google-data-analytics",
            "https://www.geeksforgeeks.org/data-analyst-roadmap/",
            "https://www.simplilearn.com/data-analyst-job-description-article",
            "https://www.udacity.com/course/data-analyst-nanodegree--nd002"
        ),
        courseDescriptions = listOf(
            "DataCamp’s track for aspiring data analysts.",
            "Google’s official data analytics certification program.",
            "Geeks for Geeks: Data Analyst Roadmap 2025 – A Complete Guide",
            "Simpli Learn: Understanding What is Data Analyst",
            "Udacity: Introduction to data analysis tools, including Jupyter Notebook, NumPy, pandas, and Matplotlib."
        )
    ),
    Job(
        title = "Backend Developer",
        timePosted = "5 days ago",
        category = "Software Development",
        description = "Hiring backend developer experienced with Firebase and Node.js.",
        image = R.drawable.data_analyst,
        courseLinks = listOf(
            "https://www.udemy.com/course/nodejs-express-mongodb/",
            "https://firebase.google.com/docs",
            "https://www.coursera.org/professional-certificates/meta-back-end-developer",
            "https://www.codecademy.com/learn/introduction-to-back-end-programming",
            "https://www.linkedin.com/learning/topics/back-end-web-development"

        ),
        courseDescriptions = listOf(
            "Master backend development with Node.js and MongoDB.",
            "Official Firebase documentation for backend developers.",
            "Meta Back-End Developer Professional Certificate",
            "Introduction to Back-End Programming",
            "Linked-In: Back-End Web Development"
        )
    ),
    Job(
        title = "Marketing Manager",
        timePosted = "1 week ago",
        category = "Marketing",
        description = "Seeking an expert in digital marketing and brand awareness.",
        image = R.drawable.programmer2,
        courseLinks = listOf(
            "https://www.udemy.com/course/digital-marketing-course/",
            "https://www.coursera.org/specializations/digital-marketing",
            "https://www.simplilearn.com/top-marketing-management-courses-article",
            "https://www.edx.org/learn/marketing-management",
            "https://www.ilfma.org/cfmm-2025/"
            ),
        courseDescriptions = listOf(
            "Learn digital marketing strategies from industry experts.",
            "A comprehensive digital marketing course by Coursera.",
            "Simpli Learn: Top Marketing Management Courses for 2025",
            "Learn marketing management with online courses and programs",
            "Illinois Certified Farmers Market Manager Course"
        )
    ),
    Job(
        title = "Full-Stack Developer",
        timePosted = "1 week ago",
        category = "Software Development",
        description = "Hiring a full-stack developer proficient in React and Django.",
        image = R.drawable.programmer,
        courseLinks = listOf(
            "https://www.udemy.com/course/react-django-full-stack/",
            "https://developer.mozilla.org/en-US/docs/Learn/Server-side/Django",
            "https://www.coursera.org/courses?query=full%20stack%20web%20development",
            "https://www.guru99.com/best-full-stack-web-developer-courses.html",
            "https://www.codespaces.com/best-full-stack-web-development-courses-certifications.html"
        ),
        courseDescriptions = listOf(
            "Learn full-stack development with React and Django.",
            "MDN's guide to backend development with Django.",
            "Coursera Master full stack web development for building complete web applications. Learn front-end and back-end technologies, including HTML, CSS, JavaScript, and databases.",
            "13 BEST Full Stack Developer Courses & Certifications (2025)",
            "Top 10 Full Stack Web Development Courses & Certifications Online in 2024"
        )
    ),
    Job(
        title = "Cybersecurity",
        timePosted = "3 hours ago",
        category = "IT Security",
        description = "Seeking an expert in cybersecurity to protect digital assets.",
        image = R.drawable.cyber_security,
        courseLinks = listOf(
            "https://www.coursera.org/professional-certificates/google-cybersecurity/",
            "https://www.udemy.com/course/cyber-security-certification/",
            "https://www.cybrary.it/",
            "https://www.sans.org/cyber-security-courses/",
            "https://www.pluralsight.com/solutions/cybersecurity"
        ),
        courseDescriptions = listOf(
            "Cybersecurity specialization by Coursera.",
            "Udemy's Cyber Security Certification Course.",
            "Introduction to Cyber Security by Cybrary.",
            "SANS Cyber Security Training Courses.",
            "Pluralsight's Cyber Security learning path."
        )
    ),
    Job(
        title = "Machine Learning",
        timePosted = "1 day ago",
        category = "Artificial Intelligence",
        description = "Hiring an ML engineer with expertise in TensorFlow and PyTorch.",
        image = R.drawable.machine_learning,
        courseLinks = listOf(
            "https://www.udacity.com/course/intro-to-machine-learning--ud120",
            "https://www.coursera.org/learn/machine-learning",
            "https://developers.google.com/machine-learning/crash-course",
            "https://www.kaggle.com/learn/intro-to-machine-learning",
            "https://fast.ai/"
        ),
        courseDescriptions = listOf(
            "Udacity's Introduction to Machine Learning Course.",
            "Machine Learning by Andrew Ng on Coursera.",
            "Google's ML Crash Course.",
            "Kaggle's Introduction to Machine Learning Course.",
            "Fast.ai's deep learning course."
        )
    ),
    Job(
        title = "Blockchain Developer",
        timePosted = "2 days ago",
        category = "Blockchain",
        description = "Looking for a blockchain developer with Solidity experience.",
        image = R.drawable.blockchain,
        courseLinks = listOf(
            "https://www.coursera.org/learn/blockchain-basics",
            "https://www.udemy.com/course/blockchain-and-bitcoin-fundamentals/",
            "https://ethereum.org/en/developers/",
            "https://www.ibm.com/topics/blockchain",
            "https://www.pluralsight.com/courses/fundamentals-blockchain"
        ),
        courseDescriptions = listOf(
            "Blockchain Basics on Coursera.",
            "Udemy's Blockchain and Bitcoin Fundamentals.",
            "Ethereum Developer Resources.",
            "IBM Blockchain Learning Path.",
            "Pluralsight's Blockchain Training."
        )
    ),
    Job(
        title = "Graphic Designer",
        timePosted = "1 day ago",
        category = "Design",
        description = "Looking for a creative designer with expertise in Photoshop and Illustrator.",
        image = R.drawable.graphic_designer,
        courseLinks = listOf(
            "https://www.udemy.com/course/adobe-photoshop-training/",
            "https://www.skillshare.com/en/browse/graphic-design",
            "https://www.coursera.org/courses?query=graphic%20design",
            "https://www.linkedin.com/learning/topics/graphic-design",
            "https://www.codecademy.com/learn/intro-to-ui-ux"
        ),
        courseDescriptions = listOf(
            "Adobe Photoshop training for beginners to advanced users.",
            "Learn graphic design skills on Skillshare.",
            "Top-rated Coursera graphic design courses.",
            "LinkedIn graphic design learning tutorials.",
            "Introduction to UI and UX design by Codecademy."
        )
    ),
    Job(
        title = "Chef",
        timePosted = "3 days ago",
        category = "Culinary Arts",
        description = "Looking for an experienced chef with a passion for creative cuisine.",
        image = R.drawable.chef,
        courseLinks = listOf(
            "https://www.udemy.com/course/essential-cooking-skills/",
            "https://www.masterclass.com/categories/food",
            "https://www.coursera.org/courses?query=cooking",
            "https://www.rouxbe.com/courses",
            "https://www.skillshare.com/en/browse/cooking"
        ),
        courseDescriptions = listOf(
            "Learn essential cooking skills with Udemy.",
            "MasterClass courses by top chefs like Gordon Ramsay.",
            "Cooking and culinary courses on Coursera.",
            "Rouxbe’s professional online culinary school.",
            "Skillshare courses for cooking enthusiasts."
        )
    ),
    Job(
        title = "Personal Trainer",
        timePosted = "5 days ago",
        category = "Health & Fitness",
        description = "Seeking a certified personal trainer to guide fitness clients.",
        image = R.drawable.trainer,
        courseLinks = listOf(
            "https://www.nasm.org/",
            "https://www.issaonline.com/certifications/personal-trainer-certification",
            "https://www.udemy.com/topic/train-the-trainer/",
            "https://www.acefitness.org/fitness-certifications/personal-trainer-certification/default.aspx",
            "https://www.coursera.org/courses?query=personal%20training"
        ),
        courseDescriptions = listOf(
            "National Academy of Sports Medicine (NASM) certification.",
            "International Sports Sciences Association (ISSA) personal training course.",
            "Udemy certification course for personal trainers.",
            "ACE Fitness personal trainer certification program.",
            "Personal training and fitness courses on Coursera."
        )
    ),
    Job(
        title = "Digital Marketer",
        timePosted = "1 week ago",
        category = "Marketing",
        description = "Seeking an expert in SEO, content marketing, and brand awareness.",
        image = R.drawable.marketing,
        courseLinks = listOf(
            "https://www.udemy.com/course/learn-digital-marketing-course/",
            "https://www.coursera.org/specializations/digital-marketing",
            "https://academy.hubspot.com/courses/digital-marketing",
            "https://www.edx.org/learn/marketing-management",
            "https://www.google.com/analytics/academy/"
        ),
        courseDescriptions = listOf(
            "Learn digital marketing strategies from Udemy.",
            "Comprehensive digital marketing course by Coursera.",
            "HubSpot’s free marketing and SEO training courses.",
            "Marketing management courses on edX.",
            "Google Analytics certification for digital marketers."
        )
    ),
    Job(
        title = "Teacher",
        timePosted = "2 weeks ago",
        category = "Education",
        description = "Looking for a passionate educator to teach online or in-person.",
        image = R.drawable.teacher,
        courseLinks = listOf(
            "https://www.coursera.org/courses?query=teaching",
            "https://www.teachaway.com/tefl-certification",
            "https://www.udemy.com/topic/teacher-training/",
            "https://www.edx.org/learn/education",
            "https://www.futurelearn.com/subjects/teaching-courses"
        ),
        courseDescriptions = listOf(
            "Teaching and education courses on Coursera.",
            "TEFL certification for teaching English abroad.",
            "Online teaching certification by Udemy.",
            "EdX’s best education and teaching courses.",
            "FutureLearn's online courses for teachers."
        )
    ),
    Job(
        title = "Financial Analyst",
        timePosted = "3 weeks ago",
        category = "Finance",
        description = "Looking for a financial analyst to provide investment insights.",
        image = R.drawable.ss,
        courseLinks = listOf(
            "https://www.coursera.org/courses?query=financial%20analysis",
            "https://www.udemy.com/topic/financial-analysis/",
            "https://corporatefinanceinstitute.com/courses/financial-analyst-training/",
            "https://www.investopedia.com/terms/f/financial-analysis.asp",
            "https://www.khanacademy.org/economics-finance-domain"
        ),
        courseDescriptions = listOf(
            "Financial analysis specialization on Coursera.",
            "Learn financial modeling on Udemy.",
            "CFI’s financial analyst training program.",
            "Investopedia’s financial analysis tutorials.",
            "Finance and investment courses on Khan Academy."
        )
    ),
    Job(
        title = "Real Estate Agent",
        timePosted = "1 month ago",
        category = "Real Estate",
        description = "Hiring an experienced real estate agent to help clients buy and sell homes.",
        image = R.drawable.real_estate,
        courseLinks = listOf(
            "https://www.udemy.com/courses/business/real-estate/",
            "https://www.kapre.com/real-estate-courses",
            "https://www.realtor.com/advice/buy/real-estate-license-online/",
            "https://www.realtor.com/",
            "https://www.coursera.org/courses?query=real%20estate"
        ),
        courseDescriptions = listOf(
            "Learn real estate investing on Udemy.",
            "Kaplan’s real estate licensing courses.",
            "How to get your real estate license online.",
            "National Association of Realtors (NAR) training.",
            "Coursera’s real estate finance and investing courses."
        )
    ),
    Job(
        title = "Photographer",
        timePosted = "1 month ago",
        category = "Media & Arts",
        description = "Looking for a creative photographer for portrait and commercial photography.",
        image = R.drawable.aa,
        courseLinks = listOf(
            "https://www.udemy.com/courses/photography-and-video/",
            "https://www.skillshare.com/en/browse/photography",
            "https://www.coursera.org/courses?query=photography",
            "https://www.nationalgeographic.com/photography/article/travel-photography-tips",
            "https://www.creativelive.com/photography"
        ),
        courseDescriptions = listOf(
            "Digital photography course on Udemy.",
            "Photography lessons on Skillshare.",
            "Photography courses on Coursera.",
            "Photography tips from National Geographic.",
            "CreativeLive’s professional photography courses."
        )
    )
)
//Photo by <a href="https://unsplash.com/@sigmund?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Sigmund</a> on <a href="https://unsplash.com/photos/woman-in-black-shirt-sitting-beside-black-flat-screen-computer-monitor-Im_cQ6hQo10?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@danny144?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Dan Nelson</a> on <a href="https://unsplash.com/photos/black-iphone-5-beside-brown-framed-eyeglasses-and-black-iphone-5-c-ah-HeguOe9k?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@heyerlein?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">h heyerlein</a> on <a href="https://unsplash.com/photos/person-with-assorted-color-paint-on-face-ndja2LJ4IcM?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//Photo by <a href="https://unsplash.com/@neotronimz?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Nirmal Rajendharkumar</a> on <a href="https://unsplash.com/photos/man-wearing-headset-drawing-88s0zVMLSqc?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@nicolasladinosilva?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Nicolas Ladino Silva</a> on <a href="https://unsplash.com/photos/selective-focus-of-woman-behind-pink-flowers-holding-red-samsung-bridge-camera-about-to-take-photo-of-flower-o2DVsV2PnHE?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@aviosly?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Avi Waxman</a> on <a href="https://unsplash.com/photos/white-and-red-houses-f9qZuKoZYoY?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@kmuza?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Carlos Muza</a> on <a href="https://unsplash.com/photos/laptop-computer-on-glass-top-table-hpjSkU2UYSU?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@awcreativeut?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Adam Winger</a> on <a href="https://unsplash.com/photos/boy-in-gray-sweater-beside-boy-in-gray-and-white-plaid-dress-shirt-7fF0iei80AQ?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@austindistel?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Austin Distel</a> on <a href="https://unsplash.com/photos/three-men-sitting-while-using-laptops-and-watching-man-beside-whiteboard-wD1LRb9OeEo?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@johnathanmphoto?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Johnathan Macedo</a> on <a href="https://unsplash.com/photos/man-in-white-chef-uniform-cooking-4NQEvxW2_4w?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//      Photo by <a href="https://unsplash.com/@victorfreitas?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Victor Freitas</a> on <a href="https://unsplash.com/photos/man-fist-bump-to-man-laying-on-ground-nlZTjUZX2qo?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>
//