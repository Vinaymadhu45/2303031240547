package com.vehicle.scheduler.algorithm;

import com.vehicle.scheduler.dto.VehicleDto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnapsackScheduler {

    public List<VehicleDto> schedule(List<VehicleDto> vehicles, int maxHours) {

        int n = vehicles.size();

        int[][] dp = new int[n + 1][maxHours + 1];

        for (int i = 1; i <= n; i++) {

            int duration = vehicles.get(i - 1).getDuration();
            int impact = vehicles.get(i - 1).getImpact();

            for (int h = 0; h <= maxHours; h++) {

                dp[i][h] = dp[i - 1][h];

                if (duration <= h) {
                    dp[i][h] = Math.max(
                            dp[i][h],
                            impact + dp[i - 1][h - duration]
                    );
                }
            }
        }

        List<VehicleDto> result = new ArrayList<>();

        int h = maxHours;

        for (int i = n; i >= 1; i--) {

            if (dp[i][h] != dp[i - 1][h]) {

                result.add(vehicles.get(i - 1));
                h -= vehicles.get(i - 1).getDuration();
            }
        }

        Collections.reverse(result);

        return result;
    }
}