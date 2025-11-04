//
//  CardModifier.swift
//  iosApp
//
//  Created by Sarvar Boltaboyev on 03/11/25.
//

import Foundation
import SwiftUI

struct CardModifier: ViewModifier {
    func body(content: Content) -> some View {
        content
            .cornerRadius(16)
            .shadow(color: Color.black.opacity(0.2), radius: 16, x: 0, y: 0)
    }
}
