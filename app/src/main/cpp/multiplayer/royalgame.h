#pragma once

#include <string>

struct RoyalGame
{
    std::string szHost = "5.57.37.97";
    int iPort = 7777;
};

inline RoyalGame GetRoyalGame()
{
    RoyalGame config;
    return config;
}
