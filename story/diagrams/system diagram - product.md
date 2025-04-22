# Copy and paste code into https://mermaid.live

## UI layer + data layer
```
classDiagram
    class MainActivity {
        + String id
        + void start()
    }
    class LoginScreen {
        + String username
        + String password
    }
    class SignupScreen {
        + String username
        + String password
    }
    class ReminderScreen {
        + String reminderDetails
        + void displayReminderHistory()  
    }
    class MedicationTrackingScreen {
        + String trackingDetails
        + void displayCalendarView()  
        + void displayAdherenceTrend()  
    }
    class AIChatbotScreen {
        + String query
        + void showChatHistory()  
    }
    class CommunitySupportScreen {
        + String postContent
    }
    class RefillManagementScreen {
        + String refillDetails
        + void displayRefillHistory() 
    }
    class ProfileScreen {
        + String profileInfo
    }
    class HealthScreen {
        + String adherenceReports
        + void generateReport()
        + void shareReport()
    }

    class LoginViewModel {
        + void loginUser()
    }
    class SignupViewModel {
        + void createAccount()
    }
    class ReminderViewModel {
        + void createReminder()
        + void adjustReminderFrequency()  
    }
    class MedicationTrackingViewModel {
        + void trackMedication()
        + void generateAdherenceReport()  
    }
    class AIChatbotViewModel {
        + void handleQuery()
        + void fetchChatHistory()  
    }
    class CommunitySupportViewModel {
        + void postCommunityContent()
    }
    class RefillManagementViewModel {
        + void manageRefill()
        + void trackMedicationSupply() 
    }
    class ProfileViewModel {
        + void updateProfile()
    }
    class HealthViewModel {
        + void analyzeAdherence()
        + void exportReport()
    }

    MainActivity --> LoginScreen : "Launches"
    MainActivity --> SignupScreen : "Launches"
    MainActivity --> ReminderScreen : "Launches"
    MainActivity --> MedicationTrackingScreen : "Launches"
    MainActivity --> AIChatbotScreen : "Launches"
    MainActivity --> CommunitySupportScreen : "Launches"
    MainActivity --> RefillManagementScreen : "Launches"
    MainActivity --> ProfileScreen : "Launches"
    MainActivity --> HealthScreen : "Launches"

    LoginScreen --> LoginViewModel : "Uses"
    SignupScreen --> SignupViewModel : "Uses"
    ReminderScreen --> ReminderViewModel : "Uses"
    MedicationTrackingScreen --> MedicationTrackingViewModel : "Uses"
    AIChatbotScreen --> AIChatbotViewModel : "Uses"
    CommunitySupportScreen --> CommunitySupportViewModel : "Uses"
    RefillManagementScreen --> RefillManagementViewModel : "Uses"
    ProfileScreen --> ProfileViewModel : "Uses"
    HealthScreen --> HealthViewModel : "Uses"

    class HealthRepository {
        + getAdherenceHistory()
        + saveAdherenceData()
    }

    HealthViewModel --> HealthRepository : "Uses"
    HealthRepository --> FirestoreDB : "Uses"

    class UserRepository {
        + getUser()
        + saveUser()
    }
    class ReminderRepository {
        + getReminder()
        + saveReminder()
    }
    class MedicationTrackingRepository {
        + getTrackingData()
        + saveTrackingData()
        + getAdherenceHistory()  
    }
    class AIChatbotRepository {
        + getQueryData()
        + saveQueryData()
    }
    class CommunitySupportRepository {
        + getPosts()
        + savePost()
    }
    class RefillManagementRepository {
        + getRefills()
        + saveRefills()
    }

    LoginViewModel --> UserRepository : "Uses"
    SignupViewModel --> UserRepository : "Uses"
    ReminderViewModel --> ReminderRepository : "Uses"
    MedicationTrackingViewModel --> MedicationTrackingRepository : "Uses"
    AIChatbotViewModel --> AIChatbotRepository : "Uses"
    CommunitySupportViewModel --> CommunitySupportRepository : "Uses"
    RefillManagementViewModel --> RefillManagementRepository : "Uses"
    ProfileViewModel --> UserRepository : "Uses"  

    class ExternalAPI {
        + getAPIData()
    }

    AIChatbotRepository --> ExternalAPI : "Calls"

    class FirestoreDB {
        + saveData()
        + getData()
    }
    class FirebaseAuth {
        + authenticateUser()
    }
    class StorageService {
        + storeData()
    }

    ReminderRepository --> FirestoreDB : "Uses"
    MedicationTrackingRepository --> FirestoreDB : "Uses"
    AIChatbotRepository --> FirestoreDB : "Uses"
    CommunitySupportRepository --> FirestoreDB : "Uses"
    UserRepository --> FirebaseAuth : "Uses"  
    RefillManagementRepository --> FirestoreDB : "Uses"

    MedicationTrackingRepository --> StorageService : "Uses"
```

## data models
```
classDiagram
    class User {
        + String id
        + String name
        + String email
        + String password
        + String birthday
        + String weight
        + String height
        + String gender
        + String profilePicture
    }

    class Medication {
        + String medicationId
        + String userId
        + String name
        + String description
        + String dosage
        + int quantityRemaining
        + Date lastTaken
        + String timeOfDay
    }

    class Reminder {
        + String reminderId
        + List<String> daysOfWeek
        + Boolean enabled
        + String timeOfDay
    }

    class Refill {
        + String refillId
        + String userId
        + String medicationId
        + int quantity
        + Date refillDate
    }

    class AdherenceLog {
        + String id
        + String medicationId
        + Date timestamp
        + String status
    }

    class ChatbotQuery {
        + String id
        + String userId
        + String query
        + String response
        + Date timestamp
    }

    class CommunityPost {
        + String id
        + String userId
        + String content
        + Date timestamp
    }

    class MedicationTask {
        + String id
        + Boolean isCompleted
        + TimeOfDay timeOfDay
        + LocalDate date
        + Boolean isRepeating
        + Frequency frequency
        + CustomFrequency customFrequency
        + LocalDate startDate
        + LocalDate endDate
    }

    User --> Medication : "1 to many"
    Medication --> MedicationTask : "1 to many"
    Medication --> Reminder : "1 to many"
    Medication --> AdherenceLog : "1 to many"
    Medication --> Refill : "1 to many"
    User --> CommunityPost : "1 to many"
    User --> ChatbotQuery : "1 to many"
```