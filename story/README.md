# 🏥 The Story Behind MediMate: Your Smart Medication Companion

## 📖 Table of Contents
1. [💊 The Struggles of Medication Management](#the-struggles-of-medication-management)
2. [🤝🏻 Meet Margaret, Jason & Daniel](#meet-margaret-jason--daniel)
3. [🏥 Challenge Statement](#challenge-statement)
4. [💡 Our Solution: MediMate](#our-solution-medimate)
   - [🎨 Product Design](#product-design)
   - [⚡ How MediMate addresses our user needs](#how-medimate-addresses-our-user-needs)
   - [📌 Product System Diagram](#product-system-diagram)
6. [🛠️ Prototype Development](#prototype-development)
   - [📌 Prototype System Diagram](#prototype-system-diagram)
   - [📷 Screens & Features](#screens-and-features)
   - [👨🏻‍💻 Implementation Process](#implementation-process)
   - [🔧 Software Components](#software-components)
   - [📂 Code Organization](#code-organization)
   - [🚀 Setup & Deployment](#setup--deployment)
7. [✨ The Glow Up Journey](#glow-up-journey)
   - [🌟 Kelyn Wong](#kelyn-wong)
   - [🌟 Gabriel Wong](#gabriel-wong)
   - [🌟 Soh Yao Hui](#soh-yao-hui)
   - [🌟 Clara Tan](#clara-tan)


## The Struggles of Medication Management
Managing medications isn’t just a challenge for patients, it’s also a major burden for caregivers. Nearly 1 in 5 adults provide unpaid assistance to an older adult relative or friend. For many caregivers, medication management is the most common medical task, with **78% responsible for preparing pill boxes, administering injections, and handling prescriptions**. Over half manage five or more medications daily, and nearly **20% juggle ten or more**. This complexity can be overwhelming, particularly when new prescriptions are added or after a hospital discharge. Many caregivers feel unprepared and ill-equipped, with two-thirds reporting issues such as medication supply problems, confusion over administration, and difficulty communicating with healthcare providers. ([National Library of Medicine](https://pmc.ncbi.nlm.nih.gov/articles/PMC5690891/))

Now, imagine juggling these responsibilities yourself, juggling multiple medications with different dosages and schedules. Morning pills, afternoon doses, evening supplements each with its own set of instructions. Add tiny print on medication labels and a busy lifestyle, and the complexity grows. These are the few struggles that **74% of individuals on long-term prescriptions** struggle with. ([Health Policy Institute](https://hpi.georgetown.edu/rxdrugs/))

<img src="images/medication proportion.png" width="150">

Medication mismanagement is a growing concern, especially for individuals on multiple prescriptions. Older adults, in particular, often take several medications to manage chronic conditions, increasing the risk of drug interactions, side effects, and missed doses. The more medications involved, the harder it becomes to track them accurately, leading to potentially serious health consequences. ([Road To Recovery](https://www.roadtorecovery.com/provider-content/senior-services-articles/medication-management-and-mismanagement…/))

### The Impact of Medication Mismanagement...
- **More doctor visits & higher medical costs** – When medications are not taken correctly, health conditions can worsen, requiring more frequent medical attention.
- **Increased risk of hospital readmissions** – Studies show that medication noncompliance contributes to a significant portion of hospital readmissions, with some estimates as high as 60%.
- **Overmedication and unnecessary prescriptions** – When doctors believe a medication isn’t working as intended, they may increase the dosage or add new prescriptions, sometimes unknowingly worsening the issue.
- **Loss of independence** – Difficulty in managing medications can lead to greater reliance on caregivers or, in some cases, the need for assisted living or nursing home care. In fact, an estimated 23% of nursing home admissions are linked to difficulties with self-administering medications.

While tools like alarms, pill organizers, and paper prescriptions aim to help, they often fall short. Many individuals still forget doses, struggle to read instructions, or feel overwhelmed by the complexity of their medication schedules. 

This is where **MediMate** steps in. 

### Meet Margaret, Jason & Daniel

To truly understand the problem, let’s meet **Margaret**, **Jason** and **Daniel**, three individuals facing different yet equally frustrating medication challenges.

#### 👵 *Margaret, 68 – Retired Teacher*  
<img src="images/margaret.jpg" width="150">

> “Did I take my pill today?”

Margaret has **hypertension and type 2 diabetes**. She has to take multiple pills daily but often forgets whether she has already taken them. Without an easy way to track her intake, she sometimes skips doses or doubles them by mistake. The small print on medication labels makes it difficult for her to read instructions, and she sometimes feels confused about when and how to take certain medications. Without clear guidance, she worries about taking the wrong dose or mixing medications improperly. She isn’t too tech-savvy, so she needs a simple and easy-to-use solution that doesn’t overwhelm her. Margaret also lives alone, and her children only visit once in a while. As a result, she often feels lonely and unmotivated, especially when it comes to managing her health.

#### 👨‍💻 *Jason, 42 – Software Engineer*  
<img src="images/jason.jpg" width="350">

> “Too many reminders, too much hassle.”

Jason has a **demanding job** and works late hours. He was recently prescribed cholesterol medication but struggles to integrate it into his daily routine. **Work stress makes him forget doses**, and he lacks the motivation to keep up with his prescriptions. He has tried setting reminders on his Google Calendar, but with multiple medications and varying schedules, he finds the sheer number of reminders overwhelming and often overlooks them. Manually keying in the medication information into his Google Calendar from labels is also time-consuming. 

####  🤝 *Daniel, 50 – Caretaker for His Father*
<img src="images/daniel.jpg" width="350">

> “Managing my father’s medications is stressful.”

Daniel is a caretaker for his 80-year-old father, who has Parkinson’s disease and heart complications, requiring over six different medications daily with varying dosages and schedules. He constantly worries about missing doses, administering the wrong medication, and ensuring prescriptions are refilled on time. Managing such a complex routine while balancing his own life can be overwhelming. Like many caretakers, Daniel faces challenges such as tracking multiple medications, ensuring adherence without constant reminders, and preventing supply shortages. The emotional and mental strain of overseeing a loved one’s health can be exhausting, often leading to stress and burnout.

## Challenge Statement
Margaret, Jason and Daniel’s struggles highlight common challenges in medication management...

- **Forgetfulness & Inconsistency:** Users need a reliable way to track and remember medications.
- **Complicated Instructions:** Users need medication details to be easier to read and understand.
- **Manual Entry Hassle:** Users need to reduce the effort required to input medication reminders to save time.
- **Overwhelming Reminders:** Users need notifications that helpful and not too intrusive/overwhelming.
- **Lack of Motivation & Support:** Users need encouragement and a sense of connection to stay engaged with their medication routine.
- **Caregiver Burden & Stress:** Caretakers need tools to simplify medication tracking, monitor adherence remotely, and manage prescriptions without feeling overwhelmed.
- **Refill & Supply Management:** Running out of medication can have serious health consequences, so users and caretakers need an easy way to track supplies and receive timely reminders for refills.

This led us to our challenge statement:  
> **How can we simplify medication management to make it more intuitive, engaging, and supportive for individuals on short or long-term medication, while also alleviating the burden on caretakers and family caregivers?**

<img src="images/medication.jpg" width="350">

## Our solution: MediMate
### Product Design  
<p align="center">
  <img src="images/logo.png" width="200">
</p>

MediMate is an AI-powered mobile application designed to simplify and enhance medication management for individuals and caregivers. By combining smart reminders, automation, and user-friendly tracking, it helps users stay on top of their prescriptions effortlessly.

With an intuitive and accessible interface, MediMate reduces the hassle of manual entry, ensures timely medication intake, and provides intelligent insights to improve adherence. It adapts to user habits, consolidates reminders to prevent notification overload, and offers seamless medication tracking all within a few taps.

Beyond just reminders, MediMate fosters motivation and support through engaging interactions and community-driven encouragement. Caregivers can monitor adherence remotely, ensuring peace of mind, while users benefit from a personalized, stress-free approach to medication management.

Designed with inclusivity and ease of use in mind, MediMate supports multiple languages and accessibility features, making it a versatile and reliable companion for anyone managing short or long-term medication.

### Product System Diagram
<img src="diagrams/system diagram - product.png">

MediMate designed to be built on Android’s recommended layered architecture, ensuring high scalability, testability, and maintainability. At the top, the UI layer features intuitive and accessible screens for each core functionality such as reminders, medication tracking, AI chatbot, and health reporting. These screens are governed by their corresponding ViewModels, which act as the bridge between UI and data.

Each ViewModel interacts with the data layer, which includes well-defined repositories responsible for managing business logic and data operations. This layer seamlessly fetches, stores, and updates information by communicating with the local/cloud database.

<img src="diagrams/data models - product.png" width="600">

The underlying structure is supported by data models that encapsulate all necessary information ranging from user profiles and medication schedules to AI-generated answers and adherence logs. This modular approach not only supports feature expansion but also makes it easy to integrate third-party services like pharmacies, doctors, and emergency contacts.

Together, this architecture enables MediMate to deliver a responsive, reliable, and amazing user experience for users and caregivers alike.

#### How MediMate Addresses Our User Needs  
| Feature | How it works | Benefits |
|---------|--------------|-------------|
| **Smart Reminders** | Users set medication schedules, and the app sends push notifications with pill names and dosage details. AI learns user behavior and adjusts reminder frequency. Snooze and confirmation options help track adherence. | Timely, structured, and consolidated alerts prevent missed doses while avoiding notification overload. Personalized reminders adjust based on habits and response patterns. |
| **Medication Tracking** | Screen displays scheduled, taken, and missed doses. Users can mark medications as taken, skipped, or postponed. A calendar view allows users to track adherence trends over time. | A clear schedule and visual progress indicators help users monitor adherence, avoid double-dosing, and track when medication was last taken. |
| **Health Tracking, Medication Adherence History & Doctor Integration** | Users can view medication history and generate weekly or monthly adherence reports. Reports can be exported as PDFs or shared directly with doctors. Linked doctor accounts allow professionals to access adherence data and suggest medication adjustments. | Logs past medication intake, tracks adherence trends, and provides insights to help users and caregivers optimize health routines. Can generate reports for healthcare professionals. |
| **AI-Powered Label Scanning** | Users take a picture of a prescription label, and AI extracts drug names, dosage, frequency, and instructions. The app auto-fills medication details and warns of possible drug interactions or food restrictions. | Reduces manual input by extracting key details from medication labels, making medication task entry seamless. Summarizes medicine information, including potential drug interactions and food restrictions. |
| **AI Chatbot** | Users can ask common medication-related questions through a chat interface. The chatbot provides answers based on a verified medical knowledge base and helps users understand dosage instructions, storage recommendations, and general medication guidelines. It can also locate the nearest pharmacy based on the user’s location and suggest available pharmacy services, such as refills or consultations. | Provides instant answers to medication-related queries, reducing the hassle of searching for reliable information. Helps users find nearby pharmacies and answers frequently asked questions verified by medical professionals. |
| **Gamification & Rewards** | Users earn streaks and badges for consistent medication adherence. Daily challenges (e.g., "Take all medications on time for a week") encourage engagement. Rewards could include in-app achievements, discounts, or charity donations. | Encourages consistency with streak tracking, achievement badges, and rewards for maintaining adherence. Users can set personal goals and track progress. |
| **Community Support, Caretaker Dashboard & Emergency SOS** | Users can join support groups based on conditions (e.g., diabetes, hypertension) and share experiences. Caregivers can connect to a linked account to receive updates on adherence. If a critical medication is missed multiple times, an SOS alert is sent to emergency contacts. | Offers peer interaction, motivation, and shared accountability through a support network. Caregivers can monitor medication adherence and receive emergency alerts if medications are repeatedly missed. |
| **Refill & Supply Management & Pharmacist Integration** | Users input pill count when adding medication, and the app tracks consumption. Refill reminders are sent when the supply is low. Integration with pharmacies enables one-click refills, and pharmacists can provide recommendations for alternative medications if needed. | Automatically tracks medication supply and sends refill alerts before running out. Can integrate with pharmacy services for easy prescription refills. |

## Prototype Development  
### Prototype System Diagram
<img src="diagrams/system diagram - prototype.png">

For our prototype system diagram, since our focus was primarily on the UI, the architecture differs from the product system diagram. We utilized the Android template's bottom navigation bar with fragments to structure the main navigation between key features. Our group concentrated on designing the necessary UI screens to display relevant information hence the increased number of screens. You can see from the diagram how the hierarchy and flow between screens are structured to support core functionalities like reminders, medication tracking, and community interaction.

It’s also important to note that some features in the prototype are simplified compared to the full product design, and not all planned features have been implemented. In particular, more complex elements such as doctor and pharmacist integration, refill & supply management, and the emergency SOS function are not included in the prototype.

<img src="diagrams/view model and repository and data models - prototype.png" width="400">

As for the ViewModel structure, only the Home, Chat, Community, and Social screens include ViewModels, enabling interactive elements like checkboxes, posting on the feed, and real-time chat messages. The Home screen’s data repository is used to simulate data retrieval, mirroring how data would typically be fetched from a repository connected to a database even though our prototype does not yet include a working database.

### Screens and features
#### 👋🏻 Welcome to our app
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/welcome.jpg" width="100">
   <img src="screens/login.jpg" width="100">
   <img src="screens/sign up.jpg" width="100">
</div>

Upon launching the app, users are greeted with a simple and intuitive welcome screen. They can log in or create an account to begin managing their medications. This streamlined onboarding ensures that even less tech-savvy users, like Margaret, can easily navigate the setup process without frustration.

#### 📷 Medication Tracking
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/home - this week view.jpg" width="100">
   <img src="screens/home - this month view.jpg" width="100">
   <img src="screens/home - this year view.jpg" width="100">
</div>

After logging/signing up, the users are greeted with the home screen. The home screen presents a clear and organized medication schedule. Users can view their daily tasks categorized into morning, afternoon, and night, reflecting the most common medication routines. They can also switch between weekly, monthly, and yearly views, making it easier to track long-term adherence and plan ahead.

This means that...
- Margaret can instantly see if she has taken her pills for the day, preventing dangerous double dosing. The clear and simple interface reduces confusion and she doesn’t need to remember or navigate through menus. The monthly and yearly view gives her a sense of accomplishment over time, encouraging consistent behavior.
- Jason can have a clutter-free overview of his schedule with medication task grouping by the time of day, simplifying his mental load so that he knows what to take and when.
- For Daniel, the clear, easy-to-understand interface makes it simple for him to teach his father how to track his own medications, empowering his father to take more control over his routine. With daily tasks neatly organized by time of day and color-coded calendar views, Daniel can step back from micromanaging, gaining peace of mind while lightening his caregiving load.

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/home - create task.jpg" width="100">
   <img src="screens/home - taking picture.jpg" width="100">
   <img src="screens/home - recommended tasks.jpg" width="100">
</div>

MediMate offers two ways to add medications...
- Manual Entry – For users who prefer to input details themselves.
- AI-Powered – Users can take a picture of their medication label, and MediMate’s AI will extract key details like dosage, frequency, and time of day, then suggest recommended medication tasks that can be easily added into the schedule. Additionally, MediMate's AI generates a summary description of the medication.

This means that...
- Margaret no longer have to struggle with small text as AI summarizes labels into large, readable tasks. She also gets guidance on how many medication to take and at what time of day without needing to understand complex medication names or dosages on medication labels.
- Jason saves time by avoiding manual entry which important for his fast-paced lifestyle as well as reduces the risk of data entry mistakes due to fatigue or stress.

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/home - expand description.jpg" width="100">
   <img src="screens/home - edit task.jpg" width="100">
   <img src="screens/home - delete task.jpg" width="100">
</div>

Once tasks are added, users can tap to expand medication descriptions, allowing them to review the AI-generated summary description. If any adjustments are needed, they can easily edit or delete tasks with a simple tap, ensuring their schedule stays accurate and up to date.

This means that...
- Margaret can easily review simplified medication instructions with one tap and update tasks if her prescription changes, without needing help from family.
- Jason can have total flexibility to adjust schedules on the fly as work hours change and can quickly remove discontinued medications to keep the app tidy.

<img src="screens/home - complete tasks.jpg" width="100">

Users can check off medications once taken. The calendar colors visually indicate progress for each day:

- 🟩 Green – All medications taken.
- 🟨 Yellow – Some medications missed.
- 🟥 Red – No medications taken.

Additionally, MediMate introduces a streak counter when users consistently take medications for three or more consecutive days, adding an element of motivation.

This means that...
- Margaret can have clear visuals (green/yellow/red) help her see her progress and know whether she took her pills. Encouraging streaks make medication feel like a positive daily achievement rather than a chore.
- Red coloring on the calendar serves as a subtle yet effective nudge when Jason starts slipping if work life gets too busy.

#### 🔔 Smart Reminders
<img src="screens/settings.jpg" width="100">

The setting of reminders is accessed through the settings screen which is accecesed from the home screen top right icon.  

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/settings - reminders.jpg" width="100">
   <img src="screens/settings - reminder set time.jpg" width="100">
   <img src="screens/settings - reminders example.jpg" width="100">
</div>

Unlike generic alarms, MediMate’s reminders are customized and consolidated. Users can...

- ✔ Enable reminders for morning, afternoon, or night on a particular day of the week if needed.
- ✔ Set specific times for notifications.
- ✔ Avoid alert overload by grouping medications into fewer, well-timed reminders.

This means that...

For Margaret, Jason, and Daniel, MediMate’s smart reminders are intuitive, non-intrusive, and customizable, helping users of all backgrounds stay on track without feeling overwhelmed. Whether it's gently nudging Margaret at the right time, fitting seamlessly into Jason’s packed schedule, or simplifying reminders for Daniel’s father, the system ensures medications are remembered and not forgotten or rushed.

#### 📊 Health analysis & medication adherance history
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Treatments - Home.png" width="100", height="250">
   <img src="screens/Treatments - Health data.png" width="100", height="250">
   <img src="screens/Treatments - Health history.png" width="100", height="250">
   <img src="screens/Treatments - Date.png" width="100", height="250">
</div>

MediMate helps users manage and track their ongoing treatments, providing individual progress bars for each medication.

From the Health Data screen, users can monitor their overall adherence trends over time, along with key biometrics—such as heart rate—which is especially critical for medications like blood thinners.

For both users and healthcare providers, MediMate generates detailed adherence reports and symptom reports. These insights make it easier to monitor compliance between appointments and support more informed treatment decisions.

#### 🤖 AI Chatbot Support
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Chatbot - Main Page.jpg" width="100">
   <img src="screens/Chatbot - Quick Options.jpg" width="100">
   <img src="screens/Chatbot - Typing Functionality.jpg" width="100">
   <img src="screens/Chatbot - Reply Functionality.jpg" width="100">
</div>

Medimate has a chatbot affecionately dubbed "Medibot" which allows users to interact with it to provide best practices and assistance in using Medimate to its fullest potential. It is a LLM powered chatbot, using the OpenAI API key, meaning it is able to provide dynamic responses and appropriate suggestions to user queries. 

However, it is not a substitute for medically sound advice given by health professionals. Given this, alongside the fact that LLMs might hallcuinate and potentially give harmful or wrong medical advice, we have also implemented guardrails into the LLM that will instruct it to not answer such questions, and instead to recommend the user to ask a qualified health professionally instead.

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Chatbot - Guardrails.jpg" width="100">
</div>

This means that...
- Medibot quickly confirms if Margaret has taken her pills, reducing her anxiety about missed or double doses. The chatbot’s simplicity helps her avoid confusion and loneliness.
- Jason juggles work stress and cholesterol medication. Medibot streamlines reminders and clarifies schedules, simplifying Jason’s daily routine and reducing mental overload.
- Daniel manages his father’s complex medications for Parkinson’s and heart conditions. Medibot clearly explains schedules, manages refills, and empowers his father to independently track medications, significantly reducing Daniel’s stress.

#### 👥 Community support
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Socials - Main Page.jpg" width="100">
   <img src="screens/Socials - Tracker.jpg" width="100">
   <img src="screens/Socials - Send Reminder.jpg" width="100">
</div>

At MediMate, we believe that strong community support is essential in turning good medication habits into great ones. To foster this, we've integrated dedicated community support features. Users can create small groups with family or friends, allowing members to view each other's daily medication tasks.

If a group member hasn't completed their tasks, other members can use the "Send Reminder" feature, helping everyone remain consistent and accountable with their medication routines.

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Socials - Community Forum.jpg" width="100">
   <img src="screens/Socials - Community Create Post.jpg" width="100">
</div>

Beyond the habit tracker, MediMate includes a community forum inspired by popular online platforms. Here, users can interact, exchange best practices, and engage in conversations about general health and wellness tips.

These mean that...
- Margaret benefits from MediMate's community groups, where her family can easily check her medication adherence and send gentle reminders, alleviating her anxiety about missed doses and providing comforting interaction.
- Jason finds motivation through community accountability. His group provides timely reminders and support, making medication management effortless and significantly reducing his daily stress.
- Daniel uses the community feature to effortlessly track his father’s medication. Group reminders and support from other caretakers help him manage refills and adherence, greatly easing his caregiving responsibilities.


#### 🎯 Gamification & rewards
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Achievement - Default.jpg" width="100", height="250">
   <img src="screens/Achievement - Badges.jpg" width="100", height="250">
   <img src="screens/Avatar - Default.jpg" width="100", height="250">
   <img src="screens/Reward - Default.jpg" width="100", height="250">
   <img src="screens/Reward - Claim.jpg" width="100", height="250">
   <img src="screens/RewardHistory - Default.jpg" width="100", height="250">
   <img src="screens/Game - default.jpg" width="100", height="250">
   <img src="screens/Game - Won.jpg" width="100", height="250">
</div>

Medimate keeps users motivated to take their medication through a fun and rewarding experience. The app introduces HealthPoints, which users earn by completing daily challenges and tasks. These points can be used to redeem rewards or play games.

Key features include:

- Achievement Page: Users earn badges and can track their weekly streaks, helping them stay consistent and celebrate their progress.
- Avatar Page: A fun visual feature where the user’s avatar evolves based on consistent medication intake.
- Reward & History Page: Displays available vouchers, tracks active and expiring rewards, and keeps a record of redeemed rewards.
- Game Page: Users can spend 100 HealthPoints to roll a gashapon machine for a chance to win random reward vouchers.

This means that...

For Margaret, Jason, and Daniel’s Father, MediMate adds a layer of fun and motivation to medication routines. From earning badges and building streaks, to watching avatars evolve and redeeming real rewards, the gamified experience encourages consistency across all ages. Whether it’s keeping Margaret engaged, giving Jason a sense of accomplishment, or motivating Daniel’s father to take ownership of his routine, the system helps users stay consistent and less reliant on constant reminders or caretaking.

#### ⚙️ Others
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/settings - set language.jpg" width="100">
   <img src="screens/change language - example 1.jpg" width="100">
   <img src="screens/change language - example 2.jpg" width="100">
   <img src="screens/settings - profile.jpg" width="100">
   <img src="screens/settings - profile edit.jpg" width="100">
   <img src="screens/settings - about app.jpg" width="100">
   <img src="screens/settings - privacy policy.jpg" width="100">
   <img src="screens/settings - terms & conditions.jpg" width="100">
   <img src="screens/dark mode - example 1.jpg" width="100">
   <img src="screens/dark mode - example 2.jpg" width="100">
</div>

Our other features of MediMate ensures accessibility for all users by offering...
- Multi-language support (English, Chinese, Spanish).
- Dark mode for better readability in different lighting conditions.
- Customizable profiles for a personalized experience.

This means that...

🔹 Margaret can change to the language that she is the most comfortable with to ensure that she understands everything clearly, boosting confidence. Dark mode and large fonts enhance readability, reducing eye strain and confusion. Additionally, She can create a profile that feels hers, fostering emotional connection with the app.

🔹 Jason can tailor the app experience to match his workflow and minimize distractions. Dark mode is great for nighttime use after long coding sessions.

🔹 Profiles let Daniel separate his own medication tasks if he has from his father’s, which is crucial for managing two lives. Language toggle help when explaining meds to his non english speaking father.

#### Story video
Through these well-integrated features, MediMate transforms medication management into a stress-free and engaging experience, perfectly addressing the needs of Margaret, Jason, Daniel, Daniel's father, and many others like them! Now, how does our app work in real life? Watch our story video to see the struggles our users face before discovering Medimate and how their lives has transformed for the better after Medimate. 
- Watch Margaret before MediMate, confused by small labels, mixing up pills, and nearly taking the wrong dose. Then see how she uses MediMate to snap a photo of her medication, understand its purpose instantly, check if she’s already taken it, and even ask questions via the chatbot finally gaining confidence in her routine.

- See Jason struggle to set up endless Google Calendar reminders and still miss doses while deep in coding. After MediMate, he quickly adds meds by snapping a photo, gets smart reminders at the right time, and even exports his health data easily for doctor visits.

- Follow Daniel, overwhelmed by his father’s medications, constantly second-guessing dosages and nagging him to take pills. After MediMate, Daniel teaches his father to use the app, monitors everything remotely via the family feature, and watches his dad stay motivated through rewards while Daniel finally gets to breathe.

<video width="600" controls>
  <source src="./CS461 AY2024-T2 G1-7 MediMate - Story Video.MP4" type="video/mp4">
  Your browser does not support the video tag.
</video>

### **Implementation process**  
When we first set out to prototype MediMate, our team committed to following the Agile Software Development Life Cycle (SDLC). We embraced an iterative, user-focused approach with frequent check-ins, feedback loops, and incremental progress. Agile gave us the flexibility to adapt our design and development process as we gathered insights and faced new challenges, which was especially important given the evolving scope of our features.

<figure align="center">
   <img src="images/agile sdlc.webp" width="500">
</figure>

We knew we wanted to create an app that was not just functional but also intuitive, engaging, and accessible. To achieve this, we looked to some of the best existing health and medication management apps for inspiration. We studied their strengths, identified common pain points, and handpicked the most effective features then refined and integrated them into MediMate to create an experience tailored to our users’ needs.

<figure align="center">
   <img src="images/acare app.png" width="500">
   <img src="images/app reference 1.png" width="200">
   <img src="images/app reference 2.png" width="200">
   <figcaption>App references</figcaption>
</figure>

Our design process began in Figma, where each team member focused on a specific feature, ensuring that every part of the app was thoughtfully crafted. However, designing in parallel came with its challenges. With each of us contributing different ideas, we quickly realized the importance of regular discussions and iterative refinement to maintain a consistent user experience.

We held weekly team meetings to iron out inconsistencies in our design and align our vision. One major design challenge we faced was the navigation structure as we had more features that were added halfway through our implementation phase. Initially, we had a dedicated "Reminders" tab in the bottom navigation bar. While reminders are a core feature of MediMate, we found that too many navigation buttons at the bottom made it cluttered. After much debate, we relocated reminders to the Settings page which was easily accessible from the home screen, making space for the Health & Medication Adherence Tracker feature to be added in and be accessible from the bottom navigation bar. This shift allowed us to provide users with deeper insights into their medication habits, helping them track their adherence over time which is a crucial addition for those managing chronic conditions.

🔗 **Figma Wireframe:** [View Prototype](https://www.figma.com/design/Y1uQW329oLIwTGIpS9DzNO/CS461---Team-7-(Prototype)?node-id=1-427&t=eDpaqmjBseSyUBGS-1)

After finalizing the Figma wireframes and agreeing on a direction, our next step was to bring the design to life through development. We adopted a collaborative approach, with each team member working on different screens while Kelyn took charge of setting up the project's base. Kelyn laid down the foundational structure of the app, including configuring the theme, styling, bottom navigation bar and designing the app logo. The bottom navigation bar was crucial, as it would be the primary way users navigate through the app, and each of us was assigned to work on a tab within the navigation.

<figure align="center">
   <img src="images/designing app logo.png" width="500">
   <figcaption>Designing app logo on svgviewer</figcaption>
</figure>

We broke the development process into individual tasks based on the screens we were responsible for. Each member focused on developing their own features, ensuring we could work in parallel. Throughout this phase, we also held weekly meetings to discuss progress, provide feedback, and ensure everyone was on the same page. These meetings were vital because they allowed us to see each other's work, share suggestions, and make sure that our different screens aligned with the overall app vision.

Once the individual screens were ready, it was time for integration. We carefully merged each member’s feature into the app, ensuring that the bottom navigation bar buttons linked seamlessly to the corresponding screens. Each of us had our dedicated section in the navigation, from medication tracking to reminders, health tracking, and AI chatbot support. This integration step was crucial for maintaining a smooth user experience as it ensured that all the individual features were now accessible within one unified app interface.

<figure align="center">
   <img src="images/bottom navigation.jpg" width="600">
   <figcaption>Bottom navigation bar</figcaption>
</figure>

After the integration, we moved on to the next phase which was refining the UI for consistency. This step involved reviewing all the screens and making adjustments to ensure they adhered to the same design principles. From font choices and button sizes to spacing and color schemes, we ensured everything felt cohesive and polished. Any discrepancies between the screens were corrected, ensuring a seamless visual experience for the user.

Once everything was more or less complete, we began doing test runs of the app. We tested the entire flow from a user’s perspective to make sure the features worked as intended. These tests helped identify usability issues or areas where the flow could be smoother. We tested everything from setting reminders to tracking medication adherence, ensuring the app was intuitive and functional. After addressing any issues that came up during testing, we refined the app further and made final tweaks to improve the user experience. The result was an app that not only looked great but also provided a smooth, engaging experience for our users.

This collaborative development process guided by Agile principles, iterative refinement, and thorough testing ensured that MediMate became a comprehensive and well-rounded solution for medication management. It was a product of teamwork, constant feedback, and dedication to providing the best experience possible for our users.

### **Software Components**  
- [Android Studio](https://developer.android.com/studio)
- [![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-%2300C853.svg?style=flat&logo=android&logoColor=white)](https://developer.android.com/jetpack/compose)  
- Kotlin 2.1+
- Gradle 8.10.2+
- SDK 26+

### **Code Organization**  
```
📂 app
┣ 📂 manifests
┃ ┣ 📜 AndroidManifest.xml
┣ 📂 kotlin+java/com/example/medimate
┃ ┣ 📂 ui             # UI components (Jetpack Compose)
┃ ┣ 📂 data           # Data layer (Repositories, DAOs)
┃ ┣ 📂 model          # Business logic (Viewmodels)
┃ ┣ 📜 BaseAcitivity.kt
┃ ┗ 📜 MainActivity.kt
┣ 📂 res
┃ ┣ 📂 anim           # Animations
┃ ┣ 📂 drawable       # Images & icons
┃ ┣ 📂 layout         # Layout XML files
┃ ┣ 📂 menu           # Menu XML files
┃ ┣ 📂 mipmap         # Launcher icons
┃ ┣ 📂 navigation     # Navigation bar
┃ ┣ 📂 values         # Strings, themes, colors
┗ ┗ 📂 xml            # Miscellaneous XML files

📂 Gradle Scripts
┃ 📜 build.gradle.kts (project)
┃ 📜 build.gradle.kts (app)
┃ 📜 proguard-rules.pro
┃ 📜 gradle.properties (project)
┃ 📜 gradle.properties (global)
┃ 📜 gradle-wrapper.properties (gradle version)
┃ 📜 libs.versions.toml (version catalog)
┃ 📜 local.properties (sdk location)
┗ 📜 settings.gradle.kts
```

### **Setup & Deployment**  
1. Clone the repository:
   ```sh
   git clone https://github.com/cs461-slay/project-cs461-ay2024-t2-g1-7.git
   cd project-cs461-ay2024-t2-g1-7
   ```
2. Open the project in Android Studio.
3. Sync Gradle and build the project.
4. Run the app on an emulator or a physical device.

## Glow Up Journey  
### Kelyn Wong
#### 🧾 Contributions
- Figma wireframe
- Project set up (bottom app navigation bar, app theming (colors/fonts), app icon design)
- Login/signup screens

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/welcome.jpg" width="100">
   <img src="screens/login.jpg" width="100">
   <img src="screens/sign up.jpg" width="100">
</div>

- Home screens (medication tracker)

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/home - this week view.jpg" width="100">
   <img src="screens/home - this month view.jpg" width="100">
   <img src="screens/home - this year view.jpg" width="100">
   <img src="screens/home - create task.jpg" width="100">
   <img src="screens/home - edit task.jpg" width="100">
   <img src="screens/home - delete task.jpg" width="100">
   <img src="screens/home - taking picture.jpg" width="100">
   <img src="screens/home - recommended tasks.jpg" width="100">
   <img src="screens/home - complete tasks.jpg" width="100">
   <img src="screens/home - expand description.jpg" width="100">
</div>

- Settings screens

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/settings.jpg" width="100">
   <img src="screens/settings - reminders.jpg" width="100">
   <img src="screens/settings - reminder set time.jpg" width="100">
   <img src="screens/settings - reminders example.jpg" width="100">
   <img src="screens/settings - set language.jpg" width="100">
   <img src="screens/change language - example 1.jpg" width="100">
   <img src="screens/change language - example 2.jpg" width="100">
   <img src="screens/settings - profile.jpg" width="100">
   <img src="screens/settings - profile edit.jpg" width="100">
   <img src="screens/settings - about app.jpg" width="100">
   <img src="screens/settings - privacy policy.jpg" width="100">
   <img src="screens/settings - terms & conditions.jpg" width="100">
</div>

#### 🌱 Growth Journey
Throughout the development of MediMate, I applied key concepts learned in class, particularly from [Unit 2 Pathway 3: UI and State](https://cs461.rizzy.lol/index-unit2-pathway3.html), [Unit 3 Pathway 2: Build a Scrollable List](https://cs461.rizzy.lol/index-unit3-pathway2.html), [Unit 3 Pathway 3: Build Beautiful Apps](https://cs461.rizzy.lol/index-unit3-pathway3.html), [Unit 4 Pathway 1: Architecture Components](https://cs461.rizzy.lol/index-unit4-pathway1.html), and [Unit 4 Pathway 2: Navigation in Jetpack Compose](https://cs461.rizzy.lol/index-unit4-pathway2.html). These lessons guided my approach to creating an intuitive, maintainable, and scalable application.

Using Jetpack Compose, I developed modular, reusable UI, ensuring smooth design flexibility. Concepts from the UI and State module helped me efficiently manage UI updates in features like adding/editing/deleting medication tasks and editing profiles. I also applied state management techniques for dynamic data handling such as medication tracking lists, enabling real-time UI updates. By following Material Design principles, I crafted a cohesive, visually appealing interface with consistent color themes and typography, reinforcing lessons from the Build Beautiful Apps module. I also prioritized accessibility and inclusivity by incorporating multi-language support, dark mode, and screen reader compatibility, making MediMate more user-friendly for a diverse audience.

For the screens I worked on, the data-model-UI architecture from the Architecture Components module is used, ensuring scalability and maintainability while maintaining separation of concerns. Insights from the Navigation in Jetpack Compose module helped me structure seamless transitions between settings and home screen.

One of the most rewarding yet challenging aspects of my work was developing the calendar view for the "This Week," "This Month," and "This Year" sections in the home screen. This feature required careful UI logic, state management, and user interaction. Below are the challenges I faced and how I overcame them...

- **Complex UI Logic with Nested Composables**  
  Implementing a dynamic calendar view required nested composables to switch between different time ranges. I used LazyVerticalGrid and HorizontalPager to ensure the layout adapted smoothly, but managing UI complexity was initially overwhelming. I tackled this by breaking down the components into smaller, reusable composables, making the structure more maintainable.  

- **Aligning Dates Dynamically & Handling Edge Cases**  
  A major challenge was ensuring date alignment. For instance, making sure the calendar always highlighted the correct current day while graying out inactive days. Handling months with different numbers of days led to unexpected UI bugs, requiring me to refine my date logic to ensure accurate rendering.  

- **Color-Coded Task Indicators for Better Visualization**  
  To improve usability, I implemented a color-coded system for medication adherence:  

  - 🟢 **Green** for fully completed tasks  
  - 🟡 **Yellow** for partially completed tasks  
  - 🔴 **Red** for missed tasks  

  This feature made it easy for users to track their medication adherence at a glance. However, implementing this logic dynamically while ensuring performance efficiency was tricky. After experimenting with different approaches, I optimized state updates to prevent unnecessary recompositions.  

- **State Management & User Interaction**  
  Making the calendar interactive allowing users to click on a day to view medication details was another challenge. I used Jetpack Compose's state management (`remember` and `mutableStateOf`) to ensure seamless updates. Initially, the state didn't always update as expected, leading to UI inconsistencies. Debugging this issue helped me gain a deeper understanding of recomposition behavior in Jetpack Compose.  

This feature pushed me to think critically about UI complexity, performance optimization, and state management. Initially, I underestimated how challenging a seemingly simple calendar UI could be. Debugging state issues and refining date logic taught me patience and problem-solving skills, and I became more comfortable working with Jetpack Compose's state handling and layout composition. Most importantly, this experience reinforced the value of breaking down problems into smaller, manageable tasks. Seeing the calendar feature come to life was incredibly fulfilling as it significantly enhanced the user experience, making medication tracking more intuitive and engaging.  

Overall, working on this project has strengthened my practical Android development skills, giving me hands-on experience in building user-friendly, interactive applications.  

### Gabriel Wong
#### 🧾 Contributions
- Figma wireframe
  
- Chatbot Screens
  
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Chatbot - Main Page.jpg" width="100">
   <img src="screens/Chatbot - Quick Options.jpg" width="100">
   <img src="screens/Chatbot - Reply Functionality.jpg" width="100">
   <img src="screens/Chatbot - Guardrails.jpg" width="100">
   <img src="screens/Chatbot - Typing Functionality.jpg" width="100">
</div>

- Socials Screens (medication tracker)

<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Socials - Main Page.jpg" width="100">
   <img src="screens/Socials - Dark Mode Example.jpg" width="100">
   <img src="screens/Socials - Tracker.jpg" width="100">
   <img src="screens/Socials - Send Reminder.jpg" width="100">
   <img src="screens/Socials - Community Forum.jpg" width="100">
   <img src="screens/Socials - Community Create Post.jpg" width="100">
</div>


#### 🌱 Growth Journey

It's surreal to believe that it's already been about 12 weeks since I had my first class of CS461. Being a complete newbie to mobile development, I wasn't sure of what to expect. But overall, it's been an enjoyable one, with many moments of "woohoo" after getting my code to work, and the satisfaction of successfully understanding a tricky Kotlin concept. I'm happy to have been given the opportunity to practice, hone, and demonstrate the skills I've learned in this project.

- **Designing Intuitive UI with Material Design**  
I tried to follow Material Design principles from class to ensure the app looked consistent and easy to use. For instance, I experimented with animations like AnimatedVisibility, fadeIn, and scaleIn to make interactions smoother and more intuitive in both the Chatbot and Socials sections. Adding progress indicators and sticking to a consistent color scheme also helped make the app more appealing and user-friendly.

- **Structured Architecture with ViewModels**  
Learning about app architecture really influenced how I structured my ViewModels (ChatViewModel and SocialsViewModel). This approach helped me organize my code better, especially important when connecting with external services like OpenAI. I realized how essential careful planning was in managing different message types and maintaining the context of conversations.

- **Overcoming Development Challenges**  
Creating the Community Forum and Socials pages was one of the most challenging yet rewarding parts of the project:

   1. Real-Time Medication Tracking: At first, keeping medication tasks updated in real-time across different family members was tricky. I used MutableStateFlow to handle state effectively, but optimizing performance required some trial-and-error and a lot of debugging.

   2. Community Interaction and Engagement:Making a Reddit-like community forum taught me how complex managing user interactions could be. Handling things like nested comments, likes, and dynamic visibility of posts required me to break down complicated UI logic into simpler, reusable components.

- **Reflections and Growth**  
Working on these features greatly improved my skills in handling complex UIs, optimizing app performance, and managing interactive states. Overall, developing MediMate’s Chatbot and Socials functionalities provided me with hands-on experience in Android app development, significantly boosting my confidence for future projects.

### Soh Yao Hui
#### 🧾 Contributions
- Figma wireframe
- Achievement Screen
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Achievement - Default.jpg" width="100", height="250">
   <img src="screens/Achievement - Badges.jpg" width="100", height="250">
</div>

- Avatar Screen
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Avatar - Default.jpg" width="100", height="250">
</div>

- Reward Screen
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Reward - Default.jpg" width="100", height="250">
   <img src="screens/Reward - Claim.jpg" width="100", height="250">
   <img src="screens/RewardHistory - Default.jpg" width="100", height="250">
</div>

- Game Screen
<div style="display: flex; flex-wrap: wrap; gap: 5px;">
   <img src="screens/Game - default.jpg" width="100", height="250">
   <img src="screens/Game - Won.jpg" width="100", height="250">
</div>

#### 🌱 Growth Journey

Through this project, I’ve gained experience in using Kotlin and Jetpack Compose to develop a functional and responsive mobile application. Working hands-on with these modern Android development tools allowed me to deepen my understanding of not just the language syntax, but also the principles of declarative UI design, state management, and component reusability.

One of the key lessons I learned was how to effectively structure project files and organize code in a way that promotes readability and maintainability. I became more familiar with best practices such as separating UI logic from business logic, leveraging ViewModels, and creating modular composables for clean and scalable interfaces.

The biggest challenge I encountered was related to UI alignment and layout composition. Ensuring that elements were properly aligned across different screen sizes and orientations tested my problem-solving skills and attention to detail, especially when working with various layout components like Column, Row, Box, and etc.

Despite the hurdles, this project has been an incredibly rewarding learning experience. I now feel much more confident in my ability to develop Android applications using Kotlin and Jetpack Compose. I'm excited to continue exploring mobile development and eventually create my own fully-fledged app from the ground up.

### Clara Tan
#### 🧾 Contributions
- Figma wireframe
- Treatment screen

#### 🌱 Growth Journey

In this project, I learnt more about Android development, including: how to translate UI designs to composables, how to implement different language options apps, how to set up notification permissions, how to set up adaptable color schemes, and how to create custom graph components for android. One regret is that I spent too long trying to use the iText and then the android pdfDocument library to properly implement the download to pdf function. Unfortunately, this was unable to work properly in the end so I gave up on the idea. Another thing was how surprising hard it was to get the graphs in android to work properly or animate nicely. In hindsight, this might have been easier if I used a library for graphs to use instead of trying to implement it using native android Canvas class. 

Overall, this project has been a valuable learning experience—from the initial concept to the final showcase. I'm excited to apply these new skills to bring mobile features into future projects.

---
