package com.gramasuvidha.portal.data.remote.mock

import com.gramasuvidha.portal.data.remote.model.Project
import com.gramasuvidha.portal.data.remote.model.TimelineUpdate

object MockDataProvider {
    fun getMockProjects(): List<Project> {
        val currentTime = System.currentTimeMillis()
        val day = 24 * 60 * 60 * 1000L

        return listOf(
            Project(
                id = "PROJ001",
                title = "Main Road Repair - Ward No. 5",
                titleKn = "ಮುಖ್ಯ ರಸ್ತೆ ದುರಸ್ತಿ - ವಾರ್ಡ್ ನಂ. 5",
                department = "Panchayat Raj Engineering Department",
                departmentKn = "ಪಂಚಾಯತ್ ರಾಜ್ ಎಂಜಿನಿಯರಿಂಗ್ ಇಲಾಖೆ",
                budget = 2500000.0,
                budgetFormatted = "Rs. 25,00,000",
                status = "IN_PROGRESS",
                completionPercentage = 65,
                expectedCompletionDate = currentTime + 45 * day,
                description = "Repairing the main road connecting the village to the highway. Work includes laying new asphalt, drainage system, and road markings.",
                descriptionKn = "ಗ್ರಾಮವನ್ನು ಹೆದ್ದಾರಿಗೆ ಸಂಪರ್ಕಿಸುವ ಮುಖ್ಯ ರಸ್ತೆಯ ದುರಸ್ತಿ. ಹೊಸ ಆಸ್ಫಾಲ್ಟ್ ಹಾಕುವುದು, ಒಳಚರಂಡಿ ವ್ಯವಸ್ಥೆ ಮತ್ತು ರಸ್ತೆ ಗುರುತುಗಳನ್ನು ಒಳಗೊಂಡಿರುತ್ತದೆ.",
                contractorName = "M/s. Sri Sai Constructions",
                contractorContact = "9876543210",
                beforeImageUrl = "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=900",
                afterImageUrl = "https://images.unsplash.com/photo-1494526585095-c41746248156?w=900",
                location = "Main Road, Near Bus Stand",
                startDate = currentTime - 30 * day,
                lastUpdated = currentTime - 2 * day,
                timelineUpdates = listOf(
                    TimelineUpdate(currentTime - 30 * day, "Project Started", "Initial survey and site preparation completed", "MILESTONE"),
                    TimelineUpdate(currentTime - 15 * day, "Progress Update", "Earthwork and base layer completed", "PROGRESS"),
                    TimelineUpdate(currentTime - 2 * day, "65% Complete", "Asphalt laying in progress", "PROGRESS")
                )
            ),
            Project(
                id = "PROJ002",
                title = "Community Borewell Installation",
                titleKn = "ಸಮುದಾಯ ಬೋರ್ವೆಲ್ ಅಳವಡಿಕೆ",
                department = "Rural Water Supply Department",
                departmentKn = "ಗ್ರಾಮೀಣ ಕುಡಿಯುವ ನೀರು ಪೂರೈಕೆ ಇಲಾಖೆ",
                budget = 850000.0,
                budgetFormatted = "Rs. 8,50,000",
                status = "COMPLETED",
                completionPercentage = 100,
                expectedCompletionDate = currentTime - 10 * day,
                description = "Installation of borewell with submersible pump and overhead tank for community water supply.",
                descriptionKn = "ಸಮುದಾಯದ ನೀರು ಸರಬರಾಜಿಗಾಗಿ ಸಬ್ಮರ್ಸಿಬಲ್ ಪಂಪ್ ಮತ್ತು ಓವರ್ಹೆಡ್ ಟ್ಯಾಂಕ್ ಹೊಂದಿರುವ ಬೋರ್ವೆಲ್ ಅಳವಡಿಕೆ.",
                contractorName = "M/s. Water Solutions India",
                contractorContact = "9876543222",
                beforeImageUrl = "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=900",
                afterImageUrl = "https://images.unsplash.com/photo-1464226184884-fa280b87c399?w=900",
                location = "Near Community Hall",
                startDate = currentTime - 90 * day,
                lastUpdated = currentTime - 10 * day,
                timelineUpdates = listOf(
                    TimelineUpdate(currentTime - 90 * day, "Geological Survey", "Survey completed and water source identified", "MILESTONE"),
                    TimelineUpdate(currentTime - 60 * day, "Borewell Drilling", "Successfully drilled to 250 feet depth", "PROGRESS"),
                    TimelineUpdate(currentTime - 10 * day, "Project Completed", "Community water supply is now active", "COMPLETION")
                )
            ),
            Project(
                id = "PROJ003",
                title = "Pond Rejuvenation Project",
                titleKn = "ಕೆರೆ ಪುನರುಜ್ಜೀವನ ಯೋಜನೆ",
                department = "Minor Irrigation Department",
                departmentKn = "ಸಣ್ಣ ನೀರಾವರಿ ಇಲಾಖೆ",
                budget = 5000000.0,
                budgetFormatted = "Rs. 50,00,000",
                status = "PLANNING",
                completionPercentage = 15,
                expectedCompletionDate = currentTime + 180 * day,
                description = "Rejuvenation of the village pond including desilting, bund strengthening, and beautification.",
                descriptionKn = "ಹಳ್ಳಿಯ ಕೆರೆಯ ಪುನರುಜ್ಜೀವನ - ಹೂಳು ತೆಗೆಯುವುದು, ದಂಡೆ ಬಲಪಡಿಸುವುದು ಮತ್ತು ಸೌಂದರ್ಯೀಕರಣ.",
                contractorName = "Tender in Progress",
                contractorContact = "To be assigned",
                beforeImageUrl = "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?w=900",
                afterImageUrl = "",
                location = "Village Center Pond",
                startDate = currentTime - 15 * day,
                lastUpdated = currentTime - day,
                timelineUpdates = listOf(
                    TimelineUpdate(currentTime - 15 * day, "Project Initiated", "Project planning and tender process started", "MILESTONE"),
                    TimelineUpdate(currentTime - day, "Design Phase", "Detailed project report is being prepared", "PROGRESS")
                )
            ),
            Project(
                id = "PROJ004",
                title = "New Community Hall Construction",
                titleKn = "ಹೊಸ ಸಮುದಾಯ ಭವನ ನಿರ್ಮಾಣ",
                department = "Rural Development Department",
                departmentKn = "ಗ್ರಾಮೀಣ ಅಭಿವೃದ್ಧಿ ಇಲಾಖೆ",
                budget = 15000000.0,
                budgetFormatted = "Rs. 1,50,00,000",
                status = "IN_PROGRESS",
                completionPercentage = 40,
                expectedCompletionDate = currentTime + 120 * day,
                description = "Construction of a multipurpose community hall for village gatherings, events, and functions.",
                descriptionKn = "ಗ್ರಾಮದ ಸಭೆಗಳು, ಕಾರ್ಯಕ್ರಮಗಳು ಮತ್ತು ಸಮಾರಂಭಗಳಿಗಾಗಿ ಬಹುಪಯೋಗಿ ಸಮುದಾಯ ಭವನದ ನಿರ್ಮಾಣ.",
                contractorName = "M/s. Grama Nirman Pvt Ltd",
                contractorContact = "9876543233",
                beforeImageUrl = "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=900",
                afterImageUrl = "https://images.unsplash.com/photo-1518005020951-eccb494ad742?w=900",
                location = "Near Gram Panchayat Office",
                startDate = currentTime - 60 * day,
                lastUpdated = currentTime - 5 * day,
                timelineUpdates = listOf(
                    TimelineUpdate(currentTime - 60 * day, "Foundation Work", "Site clearance and foundation digging completed", "MILESTONE"),
                    TimelineUpdate(currentTime - 40 * day, "40% Complete", "Wall construction is in progress", "PROGRESS")
                )
            ),
            Project(
                id = "PROJ005",
                title = "Street Light Installation",
                titleKn = "ಸ್ಟ್ರೀಟ್ ಲೈಟ್ ಅಳವಡಿಕೆ",
                department = "Electricity Department",
                departmentKn = "ವಿದ್ಯುತ್ ಇಲಾಖೆ",
                budget = 350000.0,
                budgetFormatted = "Rs. 3,50,000",
                status = "COMPLETED",
                completionPercentage = 100,
                expectedCompletionDate = currentTime - 5 * day,
                description = "Installation of 50 LED street lights in all major lanes of the village.",
                descriptionKn = "ಗ್ರಾಮದ ಎಲ್ಲಾ ಪ್ರಮುಖ ಲೇನ್ಗಳಲ್ಲಿ 50 ಎಲ್ಇಡಿ ಸ್ಟ್ರೀಟ್ ಲೈಟ್ಗಳ ಅಳವಡಿಕೆ.",
                contractorName = "M/s. Bright Solutions",
                contractorContact = "9876543244",
                beforeImageUrl = "https://images.unsplash.com/photo-1493246507139-91e8fad9978e?w=900",
                afterImageUrl = "https://images.unsplash.com/photo-1519501025264-65ba15a82390?w=900",
                location = "Throughout Village",
                startDate = currentTime - 45 * day,
                lastUpdated = currentTime - 5 * day,
                timelineUpdates = listOf(
                    TimelineUpdate(currentTime - 45 * day, "Survey Completed", "Location survey and planning completed", "MILESTONE"),
                    TimelineUpdate(currentTime - 20 * day, "Installation Phase", "Pole installation and wiring in progress", "PROGRESS"),
                    TimelineUpdate(currentTime - 5 * day, "Project Completed", "All 50 street lights installed and functioning", "COMPLETION")
                )
            )
        )
    }
}
