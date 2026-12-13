import SwiftUI

private enum Palette {
    static let navy = Color(red: 10/255, green: 34/255, blue: 67/255)
    static let blue = Color(red: 18/255, green: 101/255, blue: 173/255)
    static let gold = Color(red: 218/255, green: 151/255, blue: 31/255)
    static let ink = Color(red: 22/255, green: 44/255, blue: 66/255)
    static let muted = Color(red: 100/255, green: 119/255, blue: 137/255)
    static let canvas = Color(red: 244/255, green: 248/255, blue: 251/255)
}

struct ContentView: View {
    @State private var entries: [Int] = []
    private let goal = 2000
    private var total: Int { entries.reduce(0, +) }

    var body: some View {
        ZStack {
            Palette.canvas.ignoresSafeArea()
            ScrollView {
                VStack(alignment: .leading, spacing: 22) {
                    header
                    goalCard
                    HStack {
                        Text("Today's water log")
                            .font(.system(size: 20, weight: .bold, design: .rounded))
                            .foregroundStyle(Palette.ink)
                        Spacer()
                        if !entries.isEmpty {
                            Button("Undo") { _ = entries.popLast() }
                                .font(.system(size: 14, weight: .semibold))
                                .foregroundStyle(Palette.blue)
                        }
                    }
                    if entries.isEmpty {
                        Text("Your water entries will appear here.")
                            .font(.system(size: 15))
                            .foregroundStyle(Palette.muted)
                            .frame(maxWidth: .infinity, alignment: .leading)
                            .padding(18)
                            .background(.white, in: RoundedRectangle(cornerRadius: 16))
                    } else {
                        VStack(spacing: 9) {
                            ForEach(Array(entries.enumerated().reversed()), id: \.offset) { _, amount in
                                HStack(spacing: 12) {
                                    Image(systemName: "drop.fill")
                                        .foregroundStyle(Palette.blue)
                                    Text("\(amount) ml")
                                        .font(.system(size: 15, weight: .medium))
                                        .foregroundStyle(Palette.ink)
                                    Spacer()
                                    Text("Water")
                                        .font(.system(size: 13))
                                        .foregroundStyle(Palette.muted)
                                }
                                .padding(14)
                                .background(.white, in: RoundedRectangle(cornerRadius: 14))
                            }
                        }
                    }
                    Text("Quick add")
                        .font(.system(size: 20, weight: .bold, design: .rounded))
                        .foregroundStyle(Palette.ink)
                        .padding(.bottom, -12)
                    HStack(spacing: 10) {
                        amountButton(150)
                        amountButton(250)
                        amountButton(500)
                    }
                    Text("Daily goal is a sample. Your hydration needs may differ.")
                        .font(.system(size: 12))
                        .foregroundStyle(Palette.muted)
                        .frame(maxWidth: .infinity, alignment: .center)
                        .padding(.top, 2)
                }
                .padding(.horizontal, 20)
                .padding(.top, 14)
                .padding(.bottom, 28)
            }
        }
        .preferredColorScheme(.light)
    }

    private var header: some View {
        HStack(spacing: 15) {
            Image("SRLogo")
                .resizable()
                .scaledToFit()
                .frame(width: 84, height: 74)
                .clipShape(RoundedRectangle(cornerRadius: 12))
            VStack(alignment: .leading, spacing: 4) {
                Text("SR HydroTrack")
                    .font(.system(size: 25, weight: .bold, design: .rounded))
                    .foregroundStyle(Palette.navy)
                    .minimumScaleFactor(0.8)
                    .lineLimit(1)
                Text(Date.now.formatted(date: .complete, time: .omitted))
                    .font(.system(size: 13, weight: .medium))
                    .foregroundStyle(Palette.muted)
            }
            Spacer(minLength: 0)
        }
        .padding(.vertical, 4)
    }

    private var goalCard: some View {
        VStack(alignment: .leading, spacing: 12) {
            HStack {
                VStack(alignment: .leading, spacing: 5) {
                    Text("TODAY'S INTAKE")
                        .font(.system(size: 11, weight: .bold, design: .rounded))
                        .tracking(1)
                        .foregroundStyle(Palette.muted)
                    Text("\(total) ml")
                        .font(.system(size: 32, weight: .bold, design: .rounded))
                        .foregroundStyle(Palette.navy)
                    Text("of \(goal) ml daily goal")
                        .font(.system(size: 14))
                        .foregroundStyle(Palette.muted)
                }
                Spacer()
                ZStack {
                    Circle().stroke(Palette.canvas, lineWidth: 8)
                    Circle()
                        .trim(from: 0, to: min(Double(total) / Double(goal), 1))
                        .stroke(Palette.blue, style: StrokeStyle(lineWidth: 8, lineCap: .round))
                        .rotationEffect(.degrees(-90))
                    Image(systemName: "drop.fill")
                        .font(.system(size: 22))
                        .foregroundStyle(Palette.gold)
                }
                .frame(width: 62, height: 62)
            }
            ProgressView(value: min(Double(total), Double(goal)), total: Double(goal))
                .tint(Palette.blue)
            Text(total >= goal ? "Daily goal reached. Nice work!" : "Keep sipping through the day.")
                .font(.system(size: 13, weight: .medium))
                .foregroundStyle(total >= goal ? Palette.blue : Palette.muted)
        }
        .padding(18)
        .background(.white, in: RoundedRectangle(cornerRadius: 20))
        .shadow(color: Palette.navy.opacity(0.06), radius: 12, y: 5)
    }

    private func amountButton(_ amount: Int) -> some View {
        Button { entries.append(amount) } label: {
            VStack(spacing: 6) {
                Image(systemName: "plus")
                    .font(.system(size: 14, weight: .bold))
                Text("\(amount) ml")
                    .font(.system(size: 14, weight: .bold, design: .rounded))
            }
            .foregroundStyle(.white)
            .frame(maxWidth: .infinity)
            .frame(height: 68)
            .background(Palette.blue, in: RoundedRectangle(cornerRadius: 15))
        }
        .buttonStyle(.plain)
    }
}

#Preview {
    ContentView()
}
