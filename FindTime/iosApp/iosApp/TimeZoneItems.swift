//
//  TimeZoneItems.swift
//  iosApp
//
//  Created by Sarvar Boltaboyev on 03/11/25.
//

import Foundation
import SwiftUI
import sharedKit

class TimezoneItems: ObservableObject {
    @Published var timezones: [String] = []
    @Published var selectedTimezones = Set<String>()
    
    init() {
        self.timezones = TimeZoneHelperImpl().getTimeZoneStrings()
    }
}
