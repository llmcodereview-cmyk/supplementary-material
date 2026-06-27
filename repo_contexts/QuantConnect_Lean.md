# Technical System Context: QuantConnect/Lean

**Repository URL:** https://github.com/QuantConnect/Lean
**Primary Language:** C#
**Description:** Lean Algorithmic Trading Engine by QuantConnect (Python, C#)

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .devcontainer/
  - Dockerfile
  - devcontainer.json
- .dockerignore
- .editorconfig
- .gitattributes
- .github/
  - ISSUE_TEMPLATE/
  - funding.yml
  - pull_request_template.md
  - workflows/
- .gitignore
- .nuget/
  - NuGet.config
- .travis.yml
- .vs/
  - readme.md
- .vscode/
  - extensions.json
  - launch.json
  - launch_research.sh
  - readme.md
  - settings.json
  - tasks.json
- Algorithm.CSharp/
  - AccordVectorMachinesAlgorithm.cs
  - AccumulativeInsightPortfolioRegressionAlgorithm.cs
  - AddAlphaModelAlgorithm.cs
  - AddAndRemoveOptionContractRegressionAlgorithm.cs
  - AddAndRemoveSecuritySameLoopRegressionAlgorithm.cs
  - AddBetaIndicatorNewAssetsRegressionAlgorithm.cs
  - AddBetaIndicatorRegressionAlgorithm.cs
  - AddFutureContractWithContinuousRegressionAlgorithm.cs
  - AddFutureOptionContractDataStreamingRegressionAlgorithm.cs
  - AddFutureOptionContractFromFutureChainRegressionAlgorithm.cs
  - AddFutureOptionContractWithInternalMappedUnderlyingRegressionAlgorithm.cs
  - AddFutureOptionSingleOptionChainSelectedInUniverseFilterRegressionAlgorithm.cs
  - AddFutureUniverseSelectionModelRegressionAlgorithm.cs
  - AddOptionContractExpiresRegressionAlgorithm.cs
  - AddOptionContractFromUniverseRegressionAlgorithm.cs
  - AddOptionContractTwiceRegressionAlgorithm.cs
  - AddOptionUniverseSelectionModelRegressionAlgorithm.cs
  - AddOptionWithOnMarketOpenOnlyFilterRegressionAlgorithm.cs
  - AddRemoveOptionUniverseRegressionAlgorithm.cs
  - AddRemoveSecurityCacheRegressionAlgorithm.cs
  - AddRemoveSecurityRegressionAlgorithm.cs
  - AddRiskManagementAlgorithm.cs
  - AddTwoAndRemoveOneOptionContractRegressionAlgorithm.cs
  - AddUniverseSelectionModelAlgorithm.cs
  - AddUniverseSelectionModelCoarseAlgorithm.cs
  - AdjustedVolumeRegressionAlgorithm.cs
  - AlgorithmModeAndDeploymentTargetAlgorithm.cs
  - AllShortableSymbolsCoarseSelectionRegressionAlgorithm.cs
  - Alphas/
  - AsynchronousUniverseRegressionAlgorithm.cs
  - AutoRegressiveIntegratedMovingAverageRegressionAlgorithm.cs
  - AutomaticIndicatorWarmupDataTypeRegressionAlgorithm.cs
  - AutomaticIndicatorWarmupOptionIndicatorsMirrorContractsRegressionAlgorithm.cs
  - AutomaticIndicatorWarmupRegressionAlgorithm.cs
  - AutomaticSeedBaseRegressionAlgorithm.cs
  - AuxiliaryDataHandlersRegressionAlgorithm.cs
  - BacktestingAsynchronousOrdersRegressionAlgorithm.cs
  - BacktestingBrokerageRegressionAlgorithm.cs
  - BaseFrameworkRegressionAlgorithm.cs
  - BasicPythonIntegrationTemplateAlgorithm.cs
  - BasicSetAccountCurrencyAlgorithm.cs
  - BasicSetAccountCurrencyWithAmountAlgorithm.cs
  - BasicTemplateAlgorithm.cs
  - BasicTemplateAxosAlgorithm.cs
  - BasicTemplateCfdAlgorithm.cs
  - BasicTemplateContinuousFutureAlgorithm.cs
  - BasicTemplateContinuousFutureWithExtendedMarketAlgorithm.cs
  - BasicTemplateCryptoAlgorithm.cs
  - BasicTemplateCryptoFrameworkAlgorithm.cs
  - BasicTemplateCryptoFutureAlgorithm.cs
  - BasicTemplateCryptoFutureHourlyAlgorithm.cs
  - BasicTemplateDailyAlgorithm.cs
  - BasicTemplateEurexFuturesAlgorithm.cs
  - BasicTemplateFillForwardAlgorithm.cs
  - BasicTemplateForexAlgorithm.cs
  - BasicTemplateFrameworkAlgorithm.cs
  - BasicTemplateFutureOptionAlgorithm.cs
  - BasicTemplateFutureRolloverAlgorithm.cs
  - BasicTemplateFuturesAlgorithm.cs
  - BasicTemplateFuturesConsolidationAlgorithm.cs
  - BasicTemplateFuturesDailyAlgorithm.cs
  - BasicTemplateFuturesFrameworkAlgorithm.cs
  - BasicTemplateFuturesFrameworkWithExtendedMarketAlgorithm.cs
  - BasicTemplateFuturesHistoryAlgorithm.cs
  - BasicTemplateFuturesHistoryWithExtendedMarketHoursAlgorithm.cs
  - BasicTemplateFuturesHourlyAlgorithm.cs
  - BasicTemplateFuturesWithExtendedMarketAlgorithm.cs
  - BasicTemplateFuturesWithExtendedMarketDailyAlgorithm.cs
  - BasicTemplateFuturesWithExtendedMarketHourlyAlgorithm.cs
  - BasicTemplateHourlyAlgorithm.cs
  - BasicTemplateIndexAlgorithm.cs
  - BasicTemplateIndexDailyAlgorithm.cs
  - BasicTemplateIndexHourlyAlgorithm.cs
  - BasicTemplateIndexOptionsAlgorithm.cs
  - BasicTemplateIndexOptionsDailyAlgorithm.cs
  - BasicTemplateIndexOptionsHourlyAlgorithm.cs
  - BasicTemplateIndiaAlgorithm.cs
  - BasicTemplateIndiaIndexAlgorithm.cs
  - BasicTemplateIntrinioEconomicData.cs
  - BasicTemplateLibrary.cs
  - BasicTemplateMultiAssetAlgorithm.cs
  - BasicTemplateOptionEquityStrategyAlgorithm.cs
  - BasicTemplateOptionStrategyAlgorithm.cs
  - BasicTemplateOptionTradesAlgorithm.cs
  - BasicTemplateOptionsAlgorithm.cs
  - BasicTemplateOptionsConsolidationAlgorithm.cs
  - BasicTemplateOptionsDailyAlgorithm.cs
  - BasicTemplateOptionsFilterUniverseAlgorithm.cs
  - BasicTemplateOptionsFrameworkAlgorithm.cs
  - BasicTemplateOptionsHistoryAlgorithm.cs
  - BasicTemplateOptionsHourlyAlgorithm.cs
  - BasicTemplateSPXWeeklyIndexOptionsAlgorithm.cs
  - BasicTemplateSPXWeeklyIndexOptionsStrategyAlgorithm.cs
  - BasicTemplateTradableIndexAlgorithm.cs
  - Benchmarks/
  - BinanceCashAccountFeeRegressionAlgorithm.cs
  - BinanceCryptoFutureBnfcrCollateralRegressionAlgorithm.cs
  - BinanceMarginAccountFeeRegressionAlgorithm.cs
  - BitfinexCashAccountFeeRegressionAlgorithm.cs
  - BitfinexMarginAccountFeeRegressionAlgorithm.cs
  - BlackLittermanPortfolioOptimizationFrameworkAlgorithm.cs
  - BrokerageActivityEventHandlingAlgorithm.cs
  - BrokerageModelAlgorithm.cs
  - BubbleAlgorithm.cs
  - BybitCryptoFuturesRegressionAlgorithm.cs
  - BybitCryptoRegressionAlgorithm.cs
  - BybitCustomDataCryptoRegressionAlgorithm.cs
  - CallbackCommandRegressionAlgorithm.cs
  - CanLiquidateWithOrderPropertiesRegressionAlgorithm.cs
  - CancelOpenOrdersRegressionAlgorithm.cs
  - CapacityTests/
  - CapmAlphaRankingFrameworkAlgorithm.cs
  - CfdTimeZonesRegressionAlgorithm.cs
  - ClassicRangeConsolidatorAlgorithm.cs
  - ClassicRangeConsolidatorWithTickAlgorithm.cs
  - ClassicRenkoConsolidatorAlgorithm.cs
  - ClassicRenkoConsolidatorWithFuturesAndDefaultTickTypeRegressionAlgorithm.cs
  - ClassicRenkoConsolidatorWithFuturesQuoteTickTypeRegressionAlgorithm.cs
  - ClassicRenkoConsolidatorWithFuturesTickTypesRegressionAlgorithm.cs
  - CoarseFineAsyncUniverseRegressionAlgorithm.cs
  - CoarseFineFundamentalComboAlgorithm.cs
  - CoarseFineFundamentalRegressionAlgorithm.cs
  - CoarseFineOptionUniverseChainRegressionAlgorithm.cs
  - CoarseFundamentalImmediateSelectionRegressionAlgorithm.cs
  - CoarseFundamentalTop3Algorithm.cs
  - CoarseNoLookAheadBiasAlgorithm.cs
  - CoarseSelectionTimeRegressionAlgorithm.cs
  - CoarseSelectionsAutomaticSeedRegressionAlgorithm.cs
  - CoinbaseCryptoYearMarketTradingRegressionAlgorithm.cs
  - Collective2PortfolioSignalExportDemonstrationAlgorithm.cs
  - Collective2SignalExportDemonstrationAlgorithm.cs
  - ComboLegLimitOrderAlgorithm.cs
  - ComboLegLimitOrderAsyncAlgorithm.cs
  - ComboLimitOrderAlgorithm.cs
  - ComboLimitOrderAsyncAlgorithm.cs
  - ComboMarketOrderAlgorithm.cs
  - ComboOrderAlgorithm.cs
  - ComboOrderTicketDemoAlgorithm.cs
  - ComboOrdersFillModelAlgorithm.cs
  - CompleteOrderTagUpdateAlgorithm.cs
  - CompositeAlphaModelFrameworkAlgorithm.cs
  - CompositeIndicatorWorksAsExpectedRegressionAlgorithm.cs
  - CompositeRiskManagementModelFrameworkAlgorithm.cs
  - ConfidenceWeightedFrameworkAlgorithm.cs
  - ConsolidateDifferentTickTypesRegressionAlgorithm.cs
  - ConsolidateHourBarsIntoDailyBarsRegressionAlgorithm.cs
  - ConsolidateRegressionAlgorithm.cs
  - ConsolidateScanRegressionAlgorithm.cs
  - ConsolidateWithSizeAttributeRegressionAlgorithm.cs
  - ConsolidatorAnIdentityIndicatorRegressionAlgorithm.cs
  - ConsolidatorAndAlgorithmTimeConsistencyWithWarmupRegressionAlgorithm.cs
  - ConsolidatorStartTimeRegressionAlgorithm.cs
  - ConstituentsQC500GeneratorAlgorithm.cs
  - ConstituentsUniverseDataGeneratorAlgorithm.cs
  - ConstituentsUniverseImmediateSelectionRegressionAlgorithm.cs
  - ConstituentsUniverseRegressionAlgorithm.cs
  - ContinuousBackMonthRawFutureRegressionAlgorithm.cs
  - ContinuousFutureBackMonthRegressionAlgorithm.cs
  - ContinuousFutureHistoryRegressionAlgorithm.cs
  - ContinuousFutureHistoryTimeSpanWarmupRegressionAlgorithm.cs
  - ContinuousFutureImmediateUniverseSelectionRegressionAlgorithm.cs
  - ContinuousFutureLimitIfTouchedOrderRegressionAlgorithm.cs
  - ContinuousFutureModelsConsistencyRegressionAlgorithm.cs
  - ContinuousFutureOpenPositionsLiquidationOnDelistingRegressionAlgorithm.cs
  - ContinuousFutureRegressionAlgorithm.cs
  - ContinuousFutureRolloverBaseRegressionAlgorithm.cs
  - ContinuousFutureRolloverDailyExchangeTimeZoneAheadOfDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverDailyExchangeTimeZoneAheadOfDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverDailyExchangeTimeZoneBehindOfDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverDailyExchangeTimeZoneBehindOfDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverDailyExchangeTimeZoneSameAsDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverDailyExchangeTimeZoneSameAsDataWithIntialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverHourExchangeTimeZoneAheadOfDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverHourExchangeTimeZoneAheadOfDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverHourExchangeTimeZoneBehindOfDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverHourExchangeTimeZoneBehindOfDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverHourExchangeTimeZoneSameAsDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverHourExchangeTimeZoneSameAsDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverMinuteExchangeTimeZoneAheadOfDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverMinuteExchangeTimeZoneAheadOfDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverMinuteExchangeTimeZoneBehindOfDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverMinuteExchangeTimeZoneBehindOfDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFutureRolloverMinuteExchangeTimeZoneSameAsDataRegressionAlgorithm.cs
  - ContinuousFutureRolloverMinuteExchangeTimeZoneSameAsDataWithInitialSeedRegressionAlgorithm.cs
  - ContinuousFuturesDailyRegressionAlgorithm.cs
  - ConvertToFrameworkAlgorithm.cs
  - CorrectConsolidatedBarTypeForTickTypesAlgorithm.cs
  - CorrelationTypeComparisonRegressionAlgorithm.cs
  - CoveredAndProtectiveCallStrategiesAlgorithm.cs
  - CoveredAndProtectivePutStrategiesAlgorithm.cs
  - CoveredCallComboLimitOrderAlgorithm.cs
  - CryptoBaseCurrencyFeeRegressionAlgorithm.cs
  - CryptoFutureDailyMarginInterestRegressionAlgorithm.cs
  - CryptoFutureHourlyMarginInterestRegressionAlgorithm.cs
  - CryptoFutureLeverageBasedMarginRegressionAlgorithm.cs
  - CustomBenchmarkAlgorithm.cs
  - CustomBenchmarkRegressionAlgorithm.cs
  - CustomBrokerageMessageHandlerAlgorithm.cs
  - CustomBrokerageModelRegressionAlgorithm.cs
  - CustomBrokerageSideOrderHandlingRegressionAlgorithm.cs
  - CustomBuyingPowerModelAlgorithm.cs
  - CustomChartingAlgorithm.cs
  - CustomDataAutomaticSeedRegressionAlgorithm.cs
  - CustomDataBenchmarkRegressionAlgorithm.cs
  - CustomDataBitcoinAlgorithm.cs
  - CustomDataIndicatorExtensionsAlgorithm.cs
  - CustomDataMultiFileObjectStoreRegressionAlgorithm.cs
  - CustomDataNIFTYAlgorithm.cs
  - CustomDataObjectStoreRegressionAlgorithm.cs
  - CustomDataPropertiesRegressionAlgorithm.cs
  - CustomDataRegressionAlgorithm.cs
  - CustomDataSecurityCacheGetDataRegressionAlgorithm.cs
  - CustomDataTypeHistoryAlgorithm.cs
  - CustomDataUniverseAlgorithm.cs
  - CustomDataUniverseImmediateSelectionRegressionAlgorithm.cs
  - CustomDataUniverseRegressionAlgorithm.cs
  - CustomDataUniverseScheduledRegressionAlgorithm.cs
  - CustomDataUsingMapFileRegressionAlgorithm.cs
  - CustomDataWorksWithDifferentExchangesRegressionAlgorithm.cs
  - CustomDataZipFileEntryNamesRegressionAlgorithm.cs
  - CustomDataZipFileRegressionAlgorithm.cs
  - CustomDataZipFileSpecificEntryRegressionAlgorithm.cs
  - CustomDataZippedObjectStoreRegressionAlgorithm.cs
  - CustomFrameworkModelsAlgorithm.cs
  - CustomMarginInterestRateModelAlgorithm.cs
  - CustomModelsAlgorithm.cs
  - CustomOptionAssignmentRegressionAlgorithm.cs
  - CustomOptionExerciseModelRegressionAlgorithm.cs
  - CustomOptionPriceModelRegressionAlgorithm.cs
  - CustomPartialFillModelAlgorithm.cs
  - CustomPortfolioOptimizerRegressionAlgorithm.cs
  - CustomSecurityDataFilterRegressionAlgorithm.cs
  - CustomSecurityInitializerAlgorithm.cs
  - CustomShortableProviderRegressionAlgorithm.cs
  - CustomSignalExportDemonstrationAlgorithm.cs
  - CustomUniverseImmediateSelectionRegressionAlgorithm.cs
  - CustomUniverseSelectionModelRegressionAlgorithm.cs
  - CustomUniverseSelectionRegressionAlgorithm.cs
  - CustomUniverseWithBenchmarkRegressionAlgorithm.cs
  - CustomVolatilityModelAlgorithm.cs
  - CustomWarmUpPeriodIndicatorAlgorithm.cs
  - DYDXCryptoFuturesRegressionAlgorithm.cs
  - DailyAlgorithm.cs
  - DailyConsolidationExtendedMarketHoursWarningRegressionAlgorithm.cs
  - DailyHistoryForDailyResolutionRegressionAlgorithm.cs
  - DailyHistoryForMinuteResolutionRegressionAlgorithm.cs
  - DailyOptionChainOpenInterestDataWithStrictDailyEndTimesRegressionAlgorithm.cs
  - DailyOptionChainOpenInterestDataWithoutStrictDailyEndTimesRegressionAlgorithm.cs
  - DailyResolutionSplitRegressionAlgorithm.cs
  - DailyResolutionVsTimeSpanNoPreciseEndRegressionAlgorithm.cs
  - DailyResolutionVsTimeSpanRegressionAlgorithm.cs
  - DailyResolutionVsTimeSpanWithMinuteEquityAlgorithm.cs
  - DailyResolutionVsTimeSpanWithSecondEquityAlgorithm.cs
  - DailyResolutionVsTimeSpanWithTickResolutionEquityAlgorithm.cs
  - DailyStrictEndTimeConsolidatorsRegressionAlgorithm.cs
  - DailyStrictEndTimeDisabledConsolidatorsRegressionAlgorithm.cs
  - DataConsolidationAlgorithm.cs
  - DaylightSavingTimeHistoryRegressionAlgorithm.cs
  - DefaultFutureChainRegressionAlgorithm.cs
  - DefaultMarginComboOrderRegressionAlgorithm.cs
  - DefaultMarginMultipleOrdersRegressionAlgorithm.cs
  - DefaultOptionPriceModelRegressionAlgorithm.cs
  - DefaultSchedulingSymbolRegressionAlgorithm.cs
  - DelayedSettlementAfterManualSecurityRemovalAlgorithm.cs
  - DelistedFutureLiquidateDailyRegressionAlgorithm.cs
  - DelistedFutureLiquidateFromChainAndContinuousMidnightExpiryRegressionAlgorithm.cs
  - DelistedFutureLiquidateFromChainAndContinuousRegressionAlgorithm.cs
  - DelistedFutureLiquidateRegressionAlgorithm.cs
  - DelistedIndexOptionDivestedRegression.cs
  - DelistingEventsAlgorithm.cs
  - DelistingFutureOptionDailyRegressionAlgorithm.cs
  - DelistingFutureOptionRegressionAlgorithm.cs
  - DescendingCustomDataObjectStoreRegressionAlgorithm.cs
  - DisplacedMovingAverageRibbon.cs
  - DividendAlgorithm.cs
  - DividendRegressionAlgorithm.cs
  - DropboxBaseDataUniverseSelectionAlgorithm.cs
  - DropboxUniverseSelectionAlgorithm.cs
  - DuplicateOptionAssignmentRegressionAlgorithm.cs
  - DuplicateSecurityWithBenchmarkRegressionAlgorithm.cs
  - DuplicatedIndexOptionSubscriptionRegressionAlgorithm.cs
  - DynamicSecurityDataRegressionAlgorithm.cs
  - ETFConstituentsFrameworkAlgorithm.cs
  - ETFConstituentsFrameworkWithDifferentSelectionModelAlgorithm.cs
  - ETFGlobalRotationAlgorithm.cs
  - EmaCrossAlphaModelFrameworkRegressionAlgorithm.cs
  - EmaCrossFuturesFrontMonthAlgorithm.cs
  - EmaCrossUniverseSelectionAlgorithm.cs
  - EmaCrossUniverseSelectionFrameworkAlgorithm.cs
  - EmitInsightCryptoCashAccountType.cs
  - EmitInsightNoAlphaModelAlgorithm.cs
  - EmitInsightsAlgorithm.cs
  - EqualWeightingPortfolioConstructionModelFutureRegressionAlgorithm.cs
  - EquityMarginCallAlgorithm.cs
  - EquityOptionsUniverseSettingsRegressionAlgorithm.cs
  - EquitySplitHoldingsDailyRegressionAlgorithm.cs
  - EquitySplitHoldingsHourRegressionAlgorithm.cs
  - EquitySplitHoldingsMinuteRegressionAlgorithm.cs
  - EquityTickQuoteAdjustedModeRegressionAlgorithm.cs
  - EquityTradeAndQuotesRegressionAlgorithm.cs
  - EuropeanOptionsCannotBeExercisedBeforeExpiryRegressionAlgorithm.cs
  - ExecutionModelOrderEventsRegressionAlgorithm.cs
  - ExpiryHelperAlphaModelFrameworkAlgorithm.cs
  - ExtendedMarketHoursHistoryRegressionAlgorithm.cs
  - ExtendedMarketTradingRegressionAlgorithm.cs
  - FeeModelNotUsingAccountCurrency.cs
  - FillForwardEnumeratorOutOfOrderBarRegressionAlgorithm.cs
  - FillForwardFromWarmUpRegressionAlgorithm.cs
  - FillForwardResolutionAdjustedOnRemovalRegressionAlgorithm.cs
  - FillForwardStrictEndTimeDailyRegressionAlgorithm.cs
  - FillForwardStrictEndTimeHourRegressionAlgorithm.cs
  - FillForwardStrictEndTimeMinuteRegressionAlgorithm.cs
  - FillForwardUntilExpiryRegressionAlgorithm.cs
  - FillOutsideHoursDailyResolutionAlgorithm.cs
  - FillOutsideHoursHourResolutionAlgorithm.cs
  - FillOutsideHoursMinuteResolutionAlgorithm.cs
  - FillOutsideHoursSecondResolutionAlgorithm.cs
  - FillOutsideHoursTickResolutionAlgorithm.cs
  - FilteredIdentityAlgorithm.cs
  - FinancialAdvisorDemoAlgorithm.cs
  - FineFundamentalFilteredUniverseRegressionAlgorithm.cs
  - ForexInternalFeedOnDataHigherResolutionRegressionAlgorithm.cs
  - ForexInternalFeedOnDataSameResolutionRegressionAlgorithm.cs
  - ForexMultiResolutionRegressionAlgorithm.cs
  - ForwardDataOnlyFillModelAlgorithm.cs
  - FractionalQuantityRegressionAlgorithm.cs
  - FreePortfolioValueFixedRegressionAlgorithm.cs
  - FreePortfolioValueRegressionAlgorithm.cs
  - FuncRiskFreeRateInterestRateModelWithPythonLambda.cs
  - FundamentalCustomSelectionTimeRegressionAlgorithm.cs
  - FundamentalCustomSelectionTimeWarmupRegressionAlgorithm.cs
  - FundamentalRegressionAlgorithm.cs
  - FundamentalUniverseSelectionRegressionAlgorithm.cs
  - FutureChainInternalSubscriptionsRegressionAlgorithm.cs
  - FutureContractsExtendedMarketHoursRegressionAlgorithm.cs
  - FutureMarketOpenAndCloseRegressionAlgorithm.cs
  - FutureMarketOpenAndCloseWithExtendedMarketRegressionAlgorithm.cs
  - FutureMarketOpenConsolidatorRegressionAlgorithm.cs
  - FutureMarketOpenConsolidatorWithExtendedMarketRegressionAlgorithm.cs
  - FutureNoTimeInUniverseRegressionAlgorithm.cs
  - FutureOptionBuySellCallIntradayRegressionAlgorithm.cs
  - FutureOptionCallITMExpiryRegressionAlgorithm.cs
  - FutureOptionCallITMGreeksExpiryRegressionAlgorithm.cs
  - FutureOptionCallOTMExpiryRegressionAlgorithm.cs
  - FutureOptionChainFullDataRegressionAlgorithm.cs
  - FutureOptionChainsMultipleFullDataRegressionAlgorithm.cs
  - FutureOptionContinuousFutureRegressionAlgorithm.cs
  - FutureOptionDailyRegressionAlgorithm.cs
  - FutureOptionHourlyRegressionAlgorithm.cs
  - FutureOptionIndicatorsRegressionAlgorithm.cs
  - FutureOptionMultipleContractsInDifferentContractMonthsWithSameUnderlyingFutureRegressionAlgorithm.cs
  - FutureOptionPutITMExpiryRegressionAlgorithm.cs
  - FutureOptionPutOTMExpiryRegressionAlgorithm.cs
  - FutureOptionShortCallITMExpiryRegressionAlgorithm.cs
  - FutureOptionShortCallOTMExpiryRegressionAlgorithm.cs
  - FutureOptionShortPutITMExpiryRegressionAlgorithm.cs
  - FutureOptionShortPutOTMExpiryRegressionAlgorithm.cs
  - FutureOptionWithFutureFilterRegressionAlgorithm.cs
  - FutureSharingTickerRegressionAlgorithm.cs
  - FutureStopMarketOrderOnExtendedHoursRegressionAlgorithm.cs
  - FutureUniverseHistoryRegressionAlgorithm.cs
  - FuturesAndFutureOptionsUniverseSettingsRegressionAlgorithm.cs
  - FuturesAndFuturesOptionsExpiryTimeAndLiquidationRegressionAlgorithm.cs
  - FuturesAutomaticSeedRegressionAlgorithm.cs
  - FuturesChainFullDataRegressionAlgorithm.cs
  - FuturesChainsMultipleFullDataRegressionAlgorithm.cs
  - FuturesDailySettlementLongRegressionAlgorithm.cs
  - FuturesDailySettlementShortRegressionAlgorithm.cs
  - FuturesExpiredContractRegression.cs
  - FuturesExtendedMarketHoursRegressionAlgorithm.cs
  - FuturesFrameworkRegressionAlgorithm.cs
  - FuturesMomentumAlgorithm.cs
  - FuzzyInferenceAlgorithm.cs
  - G10CurrencySelectionModelFrameworkAlgorithm.cs
  - GetParameterRegressionAlgorithm.cs
  - HSIFutureDailyRegressionAlgorithm.cs
  - HSIFutureHourRegressionAlgorithm.cs
  - HistoricalReturnsAlphaModelFrameworkRegressionAlgorithm.cs
  - HistoryAlgorithm.cs
  - HistoryAuxiliaryDataRegressionAlgorithm.cs
  - HistoryProviderManagerRegressionAlgorithm.cs
  - HistoryTickRegressionAlgorithm.cs
  - HistoryWithCustomDataSourceRegressionAlgorithm.cs
  - HistoryWithDifferentContinuousContractDepthOffsetsRegressionAlgorithm.cs
  - HistoryWithDifferentDataMappingModeRegressionAlgorithm.cs
  - HistoryWithDifferentDataNormalizationModeRegressionAlgorithm.cs
  - HistoryWithSymbolChangesRegressionAlgorithm.cs
  - HourResolutionMappingEventRegressionAlgorithm.cs
  - HourReverseSplitRegressionAlgorithm.cs
  - HourSplitRegressionAlgorithm.cs
  - ImmediateExecutionModelMinimumOrderMarginRegressionAlgorithm.cs
  - ImmediateExecutionModelWorksWithBinanceFeeModel.cs
  - InceptionDateSelectionRegressionAlgorithm.cs
  - IndexOptionBearCallSpreadAlgorithm.cs
  - IndexOptionBearPutSpreadAlgorithm.cs
  - IndexOptionBullCallSpreadAlgorithm.cs
  - IndexOptionBullPutSpreadAlgorithm.cs
  - IndexOptionBuySellCallIntradayRegressionAlgorithm.cs
  - IndexOptionCallButterflyAlgorithm.cs
  - IndexOptionCallCalendarSpreadAlgorithm.cs
  - IndexOptionCallITMExpiryDailyRegressionAlgorithm.cs
  - IndexOptionCallITMExpiryRegressionAlgorithm.cs
  - IndexOptionCallITMGreeksExpiryRegressionAlgorithm.cs
  - IndexOptionCallOTMExpiryDailyRegressionAlgorithm.cs
  - IndexOptionCallOTMExpiryRegressionAlgorithm.cs
  - IndexOptionChainApisConsistencyRegressionAlgorithm.cs
  - IndexOptionIndicatorsRegressionAlgorithm.cs
  - IndexOptionIronCondorAlgorithm.cs
  - IndexOptionModelsConsistencyRegressionAlgorithm.cs
  - IndexOptionPutButterflyAlgorithm.cs
  - IndexOptionPutCalendarSpreadAlgorithm.cs
  - IndexOptionPutITMExpiryRegressionAlgorithm.cs
  - IndexOptionPutOTMExpiryRegressionAlgorithm.cs
  - IndexOptionScaledStrikeRegressionAlgorithm.cs
  - IndexOptionShortCallITMExpiryRegressionAlgorithm.cs
  - IndexOptionShortCallOTMExpiryRegressionAlgorithm.cs
  - IndexOptionShortPutITMExpiryRegressionAlgorithm.cs
  - IndexOptionShortPutOTMExpiryRegressionAlgorithm.cs
  - IndexOptionsUniverseSettingsRegressionAlgorithm.cs
  - IndexSecurityCanBeTradableRegressionAlgorithm.cs
  - IndexSecurityIsNotTradableRegressionAlgorithm.cs
  - IndiaDataRegressionAlgorithm.cs
  - IndicatorBasedOptionPricingModelIndexOptionRegressionAlgorithm.cs
  - IndicatorBasedOptionPricingModelRegressionAlgorithm.cs
  - IndicatorHistoryAlgorithm.cs
  - IndicatorHistoryRegressionAlgorithm.cs
  - IndicatorSelectorsWorkWithDifferentOptions.cs
  - IndicatorSuiteAlgorithm.cs
  - IndicatorVolatilityModelAlgorithm.cs
  - IndicatorWarmupAlgorithm.cs
  - IndicatorWithRenkoBarsRegressionAlgorithm.cs
  - IndustryStandardSecurityIdentifiersRegressionAlgorithm.cs
  - InsightScoringRegressionAlgorithm.cs
  - InsightTagAlphaRegressionAlgorithm.cs
  - InsightWeightingFrameworkAlgorithm.cs
  - InsufficientBuyingPowerForAutomaticExerciseRegressionAlgorithm.cs
  - InsufficientMarginOrderUpdateRegressionAlgorithm.cs
  - InteractiveBrokersBrokerageDisablesIndexOptionsExerciseRegressionAlgorithm.cs
  - InternalSubscriptionHistoryRequestAlgorithm.cs
  - IronCondorStrategyAlgorithm.cs
  - IsMarketOpenCheckAlgorithm.cs
  - IsMarketOpenCheckWithExtendedMarketHoursAlgorithm.cs
  - LargeQuantityOptionStrategyAlgorithm.cs
  - LeveragePrecedenceRegressionAlgorithm.cs
  - LimitFillRegressionAlgorithm.cs
  - LimitIfTouchedAsyncRegressionAlgorithm.cs
  - LimitIfTouchedRegressionAlgorithm.cs
  - LimitOrdersAreFilledAfterHoursForFuturesRegressionAlgorithm.cs
  - LiquidETFUniverseFrameworkAlgorithm.cs
  - LiquidateAllExceptSpecifiedSymbolRegressionAlgorithm.cs
  - LiquidateRegressionAlgorithm.cs
  - LiquidateUsingSetHoldingsRegressionAlgorithm.cs
  - LiquidatingMultipleOptionStrategiesRegressionAlgorithm.cs
  - LiveFeaturesAlgorithm.cs
  - LongAndShortButterflyCallStrategiesAlgorithm.cs
  - LongAndShortButterflyPutStrategiesAlgorithm.cs
  - LongAndShortCallCalendarSpreadStrategiesAlgorithm.cs
  - LongAndShortPutCalendarSpreadStrategiesAlgorithm.cs
  - LongAndShortStraddleStrategiesAlgorithm.cs
  - LongAndShortStrangleStrategiesAlgorithm.cs
  - LongOnlyAlphaStreamAlgorithm.cs
  - MACDTrendAlgorithm.cs
  - MacdAlphaModelFrameworkRegressionAlgorithm.cs
  - ManualContinuousFuturesPositionRolloverFromSymbolChangedEventHandlerRegressionAlgorithm.cs
  - ManualContinuousFuturesPositionRolloverRegressionAlgorithm.cs
  - ManuallySetMarketHoursAndSymbolPropertiesDatabaseEntriesAlgorithm.cs
  - MappedBenchmarkRegressionAlgorithm.cs
  - MarginCallClosedMarketRegressionAlgorithm.cs
  - MarginCallEventsAlgorithm.cs
  - MarginRemainingRegressionAlgorithm.cs
  - MarketImpactSlippageModelRegressionAlgorithm.cs
  - MarketOnCloseOrderAsyncRegressionAlgorithm.cs
  - MarketOnCloseOrderBufferCheckRegressionAlgorithm.cs
  - MarketOnCloseOrderBufferExtendedMarketHoursRegressionAlgorithm.cs
  - MarketOnCloseOrderBufferRegressionAlgorithm.cs
  - MarketOnCloseOrderFillsOnCloseTradeWithTickResolutionAlgorithm.cs
  - MarketOnCloseOrderRegressionAlgorithm.cs
  - MarketOnOpenOnCloseAlgorithm.cs
  - MarketOnOpenOrderAsyncRegressionAlgorithm.cs
  - MarketOnOpenOrderFillsOnOpenTradeWithTickResolutionAlgorithm.cs
  - MarketOnOpenOrderRegressionAlgorithm.cs
  - MarketOrdersAreSupportedOnExtendedHoursForFuturesRegressionAlgorithm.cs
  - MaximumDrawdownPercentPerSecurityFrameworkRegressionAlgorithm.cs
  - MaximumDrawdownPercentPortfolioFrameworkRegressionAlgorithm.cs
  - MaximumSectorExposureRiskManagementModelFrameworkRegressionAlgorithm.cs
  - MaximumUnrealizedProfitPercentPerSecurityFrameworkRegressionAlgorithm.cs
  - MeanReversionPortfolioAlgorithm.cs
  - MeanVarianceOptimizationFrameworkAlgorithm.cs
  - MinimumOrderMarginRegressionAlgorithm.cs
  - MinimumOrderSizeRegressionAlgorithm.cs
  - MissingTickDataAlgorithm.cs
  - MovingAverageCrossAlgorithm.cs
  - MultiResolutionConsolidators.cs
  - MultiUniverseSharedSecurityRegressionAlgorithm.cs
  - MultipleSymbolConsolidationAlgorithm.cs
  - NakedCallStrategyAlgorithm.cs
  - NakedPutStrategyAlgorithm.cs
  - NakedShortOptionStrategyOverMarginAlgorithm.cs
  - NamedArgumentsRegression.cs
  - NikkeiIndexRegressionAlgorithm.cs
  - NoMarginCallExpectedRegressionAlgorithm.cs
  - NoMarginCallOutsideRegularHoursRegressionAlgorithm.cs
  - NoMinimumOrderMarginRegressionAlgorithm.cs
  - NoUniverseSelectorRegressionAlgorithm.cs
  - NonDynamicOptionsFilterRegressionAlgorithm.cs
  - NullBuyingPowerOptionBullCallSpreadAlgorithm.cs
  - NullMarginComboOrderRegressionAlgorithm.cs
  - NullMarginMultipleOrdersRegressionAlgorithm.cs
  - NullOptionAssignmentRegressionAlgorithm.cs
  - NumeraiSignalExportDemonstrationAlgorithm.cs
  - ObjectStoreExampleAlgorithm.cs
  - OnEndOfDayAddDataRegressionAlgorithm.cs
  - OnEndOfDayInternalSecurityRegressionAlgorithm.cs
  - OnEndOfDayRegressionAlgorithm.cs
  - OnOrderEventExceptionRegression.cs
  - OnWarmupFinishedNoWarmup.cs
  - OnWarmupFinishedRegressionAlgorithm.cs
  - OpenInterestFuturesRegressionAlgorithm.cs
  - OpeningBreakoutAlgorithm.cs
  - OptionAssignmentRegressionAlgorithm.cs
  - OptionAssignmentStatisticsRegressionAlgorithm.cs
  - OptionChainApisConsistencyRegressionAlgorithm.cs
  - OptionChainConsistencyRegressionAlgorithm.cs
  - OptionChainFullDataRegressionAlgorithm.cs
  - OptionChainIncludeWeeklysByDefaultRegressionAlgorithm.cs
  - OptionChainProviderAlgorithm.cs
  - OptionChainSubscriptionRemovalRegressionAlgorithm.cs
  - OptionChainUniverseImmediateSelectionRegressionAlgorithm.cs
  - OptionChainUniverseRemovalRegressionAlgorithm.cs
  - OptionChainedAndUniverseSelectionRegressionAlgorithm.cs
  - OptionChainedUniverseSelectionModelRegressionAlgorithm.cs
  - OptionChainsMultipleFullDataRegressionAlgorithm.cs
  - OptionDataNullReferenceRegressionAlgorithm.cs
  - OptionDelistedDataRegressionAlgorithm.cs
  - OptionEquityBaseStrategyRegressionAlgorithm.cs
  - OptionEquityBearCallLadderRegressionAlgorithm.cs
  - OptionEquityBearCallSpreadRegressionAlgorithm.cs
  - OptionEquityBearCallSpreadSetHoldingsRegressionAlgorithm.cs
  - OptionEquityBearPutLadderRegressionAlgorithm.cs
  - OptionEquityBearPutSpreadRegressionAlgorithm.cs
  - OptionEquityBoxSpreadRegressionAlgorithm.cs
  - OptionEquityBullCallLadderRegressionAlgorithm.cs
  - OptionEquityBullCallSpreadRegressionAlgorithm.cs
  - OptionEquityBullPutLadderRegressionAlgorithm.cs
  - OptionEquityBullPutSpreadRegressionAlgorithm.cs
  - OptionEquityCallBackspreadRegressionAlgorithm.cs
  - OptionEquityCallButterflyRegressionAlgorithm.cs
  - OptionEquityCallCalendarSpreadRegressionAlgorithm.cs
  - OptionEquityConversionRegressionAlgorithm.cs
  - OptionEquityCoveredCallRegressionAlgorithm.cs
  - OptionEquityCoveredPutRegressionAlgorithm.cs
  - OptionEquityIronButterflyRegressionAlgorithm.cs
  - OptionEquityIronCondorRegressionAlgorithm.cs
  - OptionEquityJellyRollRegressionAlgorithm.cs
  - OptionEquityProtectiveCollarRegressionAlgorithm.cs
  - OptionEquityPutBackspreadRegressionAlgorithm.cs
  - OptionEquityPutButterflyRegressionAlgorithm.cs
  - OptionEquityPutCalendarSpreadRegressionAlgorithm.cs
  - OptionEquityReverseConversionRegressionAlgorithm.cs
  - OptionEquityShortBoxSpreadRegressionAlgorithm.cs
  - OptionEquityShortButterflyCallRegressionAlgorithm.cs
  - OptionEquityShortButterflyPutRegressionAlgorithm.cs
  - OptionEquityShortCallBackspreadRegressionAlgorithm.cs
  - OptionEquityShortIronButterflyRegressionAlgorithm.cs
  - OptionEquityShortIronCondorRegressionAlgorithm.cs
  - OptionEquityShortJellyRollRegressionAlgorithm.cs
  - OptionEquityShortPutBackspreadRegressionAlgorithm.cs
  - OptionEquityStraddleRegressionAlgorithm.cs
  - OptionEquityStrangleRegressionAlgorithm.cs
  - OptionEquityStrategyMatcherRegressionAlgorithm.cs
  - OptionExerciseAssignRegressionAlgorithm.cs
  - OptionExerciseOnExpiryAndNonTradableDateRegressionAlgorithm.cs
  - OptionExerciseOnExpiryAndNonTradableDateWithOptionSelectionRegressionAlgorithm.cs
  - OptionExerciseRegressionAlgorithm.cs
  - OptionExpiryDateOnHolidayCase.cs
  - OptionExpiryDateTodayRegressionAlgorithm.cs
  - OptionGreeksRegressionAlgorithm.cs
  - OptionIndicatorsMirrorContractsRegressionAlgorithm.cs
  - OptionIndicatorsRegressionAlgorithm.cs
  - OptionModelsConsistencyRegressionAlgorithm.cs
  - OptionNoTimeInUniverseRegressionAlgorithm.cs
  - OptionOTMExpiryOrderHasZeroPriceRegressionAlgorithm.cs
  - OptionOpenInterestRegressionAlgorithm.cs
  - OptionOrdersOnSplitRegressionAlgorithm.cs
  - OptionPriceModelForOptionStylesBaseRegressionAlgorithm.cs
  - OptionPriceModelForSupportedAmericanOptionRegressionAlgorithm.cs
  - OptionPriceModelForSupportedAmericanOptionTimeSpanWarmupRegressionAlgorithm.cs
  - OptionPriceModelForSupportedEuropeanOptionRegressionAlgorithm.cs
  - OptionPriceModelForSupportedEuropeanOptionTimeSpanWarmupRegressionAlgorithm.cs
  - OptionPriceModelForUnsupportedAmericanOptionRegressionAlgorithm.cs
  - OptionPriceModelForUnsupportedAmericanOptionTimeSpanWarmupRegressionAlgorithm.cs
  - OptionPriceModelForUnsupportedEuropeanOptionRegressionAlgorithm.cs
  - OptionPriceModelForUnsupportedEuropeanOptionTimeSpanWarmupRegressionAlgorithm.cs
  - OptionRenameDailyRegressionAlgorithm.cs
  - OptionRenameRegressionAlgorithm.cs
  - OptionResolutionRegressionAlgorithm.cs
  - OptionShortCallMarginCallEventsAlgorithm.cs
  - OptionSplitRegressionAlgorithm.cs
  - OptionSplitWarmupRegressionAlgorithm.cs
  - OptionStrategyFactoryMethodsBaseAlgorithm.cs
  - OptionStrategyFilteringUniverseBaseAlgorithm.cs
  - OptionStrategyFilteringUniverseBoxSpreadRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseCallButterflyRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseCallCalendarSpreadRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseCallLadderRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseCallSpreadRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseConversionRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseIronCondorRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseJellyRollRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseProtectiveCollarRegressionAlgorithm.cs
  - OptionStrategyFilteringUniversePutButterflyRegressionAlgorithm.cs
  - OptionStrategyFilteringUniversePutCalendarSpreadRegressionAlgorithm.cs
  - OptionStrategyFilteringUniversePutLadderRegressionAlgorithm.cs
  - OptionStrategyFilteringUniversePutSpreadRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseSingleCallRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseSinglePutRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseStraddleRegressionAlgorithm.cs
  - OptionStrategyFilteringUniverseStrangleRegressionAlgorithm.cs
  - OptionStrategyMarginCallEventsAlgorithm.cs
  - OptionSymbolCanonicalRegressionAlgorithm.cs
  - OptionTimeSliceRegressionAlgorithm.cs
  - OptionUniverseFilterGreeksRegressionAlgorithm.cs
  - OptionUniverseFilterGreeksShortcutsRegressionAlgorithm.cs
  - OptionUniverseFilterOptionsDataLinqRegressionAlgorithm.cs
  - OptionUniverseFilterOptionsDataRegressionAlgorithm.cs
  - OptionUniverseHistoryRegressionAlgorithm.cs
  - OptionsAutomaticSeedRegressionAlgorithm.cs
  - OptionsExpiredContractRegression.cs
  - OptionsMarginCallEventsAlgorithmBase.cs
  - OrderImmutabilityRegressionAlgorithm.cs
  - OrderSubmissionDataRegressionAlgorithm.cs
  - OrderTicketAssignmentDemoAlgorithm.cs
  - OrderTicketDemoAlgorithm.cs
  - ParameterizedAlgorithm.cs
  - PearsonCorrelationPairsTradingAlphaModelFrameworkAlgorithm.cs
  - PeriodBasedHistoryRequestNotAllowedWithTickResolutionRegressionAlgorithm.cs
  - PeriodConsolidatorRegressionAlgorithm.cs
  - PersistentCustomDataUniverseRegressionAlgorithm.cs
  - PortfolioOptimizationNumericsAlgorithm.cs
  - PortfolioRebalanceOnCustomFuncRegressionAlgorithm.cs
  - PortfolioRebalanceOnDateRulesRegressionAlgorithm.cs
  - PortfolioRebalanceOnInsightChangesRegressionAlgorithm.cs
  - PortfolioRebalanceOnSecurityChangesRegressionAlgorithm.cs
  - PortfolioTargetTagsRegressionAlgorithm.cs
  - ProcessSplitSymbolsRegressionAlgorithm.cs
  - Properties/
  - QLOptionPricingModelRegressionAlgorithm.cs
  - QuantConnect.Algorithm.CSharp.csproj
  - QuitAfterInitializationRegressionAlgorithm.cs
  - QuitInInitializationRegressionAlgorithm.cs
  - RangeConsolidatorAlgorithm.cs
  - RangeConsolidatorWithTickAlgorithm.cs
  - RawDataRegressionAlgorithm.cs
  - RawPricesCoarseUniverseAlgorithm.cs
  - RawPricesUniverseRegressionAlgorithm.cs
  - RegisterIndicatorRegressionAlgorithm.cs
  - RegressionAlgorithm.cs
  - RegressionChannelAlgorithm.cs
  - RegressionTests/
  - RemoveUnderlyingRegressionAlgorithm.cs
  - ResolutionSwitchingAlgorithm.cs
  - RevertComboOrderPositionsAlgorithm.cs
  - RiskParityPortfolioAlgorithm.cs
  - RiskParityPortfolioWeightsCheckAlgorithm.cs
  - RollOutFrontMonthToBackMonthOptionUsingCalendarSpreadRegressionAlgorithm.cs
  - RollingWindowAlgorithm.cs
  - RsiAlphaModelFrameworkRegressionAlgorithm.cs
  - SamcoBasicTemplateOptionsAlgorithm.cs
  - ScaledFillForwardDataRegressionAlgorithm.cs
  - ScaledRawDataNormalizationModeNotAllowedSecuritiesAlgorithm.cs
  - ScaledRawHistoryAlgorithm.cs
  - ScheduledEventsAlgorithm.cs
  - ScheduledEventsOrderRegressionAlgorithm.cs
  - ScheduledQueuingAlgorithm.cs
  - ScheduledUniverseRegressionAlgorithm.cs
  - ScheduledUniverseSelectionModelRegressionAlgorithm.cs
  - SectorExposureRiskFrameworkAlgorithm.cs
  - SectorWeightingFrameworkAlgorithm.cs
  - SecurityCustomPropertiesAlgorithm.cs
  - SecurityInitializationOnReAdditionForEquityRegressionAlgorithm.cs
  - SecurityInitializationOnReAdditionForManuallyAddedFutureContractRegressionAlgorithm.cs
  - SecurityInitializationOnReAdditionForManuallyAddedOptionRegressionAlgorithm.cs
  - SecurityInitializationOnReAdditionForSelectedOptionRegressionAlgorithm.cs
  - SecurityInitializationOnReAdditionForUniverseSelectionRegressionAlgorithm.cs
  - SecuritySeederRegressionAlgorithm.cs
  - SecuritySessionDailyNoPreciseEndTimeRegressionAlgorithm.cs
  - SecuritySessionExtendedMarketHoursRegressionAlgorithm.cs
  - SecuritySessionRegressionAlgorithm.cs
  - SecuritySessionWithChangeOfResolutionRegressionAlgorithm.cs
  - SecuritySessionWithDailyResolutionRegressionAlgorithm.cs
  - SecuritySessionWithFutureContractRegressionAlgorithm.cs
  - SecuritySessionWithFuturesExtendedMarketHoursRegressionAlgorithm.cs
  - SecuritySessionWithFuturesRegressionAlgorithm.cs
  - SecuritySessionWithOptionRegressionAlgorithm.cs
  - SecurityToSymbolRegressionAlgorithm.cs
  - SetAccountCurrencyCashBuyingPowerModelRegressionAlgorithm.cs
  - SetAccountCurrencySecurityMarginModelRegressionAlgorithm.cs
  - SetCashOnDataRegressionAlgorithm.cs
  - SetCustomSettlementModelRegressionAlgorithm.cs
  - SetDataNormalizationModeOnAddSecurityAlgorithm.cs
  - SetEquityDataNormalizationModeOnAddEquity.cs
  - SetHoldingReturnsOrderTicketsRegressionAlgorithm.cs
  - SetHoldingsAsyncRegressionAlgorithm.cs
  - SetHoldingsFutureRegressionAlgorithm.cs
  - SetHoldingsLiquidateExistingHoldingsMultipleTargetsRegressionAlgorithm.cs
  - SetHoldingsMarketOnOpenRegressionAlgorithm.cs
  - SetHoldingsMultipleTargetsRegressionAlgorithm.cs
  - SetHoldingsRegressionAlgorithm.cs
  - ShortInterestFeeRegressionAlgorithm.cs
  - ShortableProviderOrdersRejectedRegressionAlgorithm.cs
  - SingleOptionPositionGroupBuyingPowerModelRegressionAlgorithm.cs
  - SmaCrossUniverseSelectionAlgorithm.cs
  - SparseDataRegressionAlgorithm.cs
  - SplitEquityRegressionAlgorithm.cs
  - SplitOnTradeBuilderRegressionAlgorithm.cs
  - SplitPartialShareRegressionAlgorithm.cs
  - SpreadExecutionModelRegressionAlgorithm.cs
  - StableCoinsRegressionAlgorithm.cs
  - StandardDeviationExecutionModelRegressionAlgorithm.cs
  - StartingCapitalRegressionAlgorithm.cs
  - StatisticsResultsAlgorithm.cs
  - StochasticIndicatorAndSubIndicatorsWarmUpRegressionAlgorithm.cs
  - StochasticIndicatorWarmsUpProperlyRegressionAlgorithm.cs
  - StopLimitOrderRegressionAlgorithm.cs
  - StopLimitOrderRegressionAsyncAlgorithm.cs
  - StopLossOnOrderEventRegressionAlgorithm.cs
  - StopMarketOrderAsyncRegressionAlgorithm.cs
  - StopMarketOrderRegressionAlgorithm.cs
  - StressSymbols.cs
  - StressSymbolsAlgorithm.cs
  - StrictEndTimeLowerResolutionFillForwardRegressionAlgorithm.cs
  - StrictEndTimeLowerResolutionFillForwardWithExtendedMarketHoursRegressionAlgorithm.cs
  - StringToSymbolImplicitConversionRegressionAlgorithm.cs
  - SwitchDataModeRegressionAlgorithm.cs
  - TickDataFilteringAlgorithm.cs
  - TickHistoryRequestWithoutTickSubscriptionRegressionAlgorithm.cs
  - TickQuoteBarConsolidatorWithDefaultTickTypeRegressionAlgorithm.cs
  - TickQuoteBarConsolidatorWithTickTypeRegressionAlgorithm.cs
  - TickTradeBarConsolidatorWithDefaultTickTypeRegressionAlgorithm.cs
  - TickTradeBarConsolidatorWithQuoteTickTypeRegressionAlgorithm.cs
  - TickTradeBarConsolidatorWithTradeTickTypeRegressionAlgorithm.cs
  - TiingoPriceAlgorithm.cs
  - TimeInForceAlgorithm.cs
  - TimeRulesDefaultTimeZoneRegressionAlgorithm.cs
  - TotalPortfolioValueRegressionAlgorithm.cs
  - TradeStationBrokerageTradeWithOutsideRegularMarketHoursParameter.cs
  - TradingNotAddedEquitiesRegressionAlgorithm.cs
  - TradingNotAddedOptionsRegressionAlgorithm.cs
  - TrailingStopOrderAsyncRegressionAlgorithm.cs
  - TrailingStopOrderRegressionAlgorithm.cs
  - TrailingStopRiskFrameworkRegressionAlgorithm.cs
  - TrainingExampleAlgorithm.cs
  - TrainingInitializeRegressionAlgorithm.cs
  - TwoLegCurrencyConversionRegressionAlgorithm.cs
  - UniverseOnlyRegressionAlgorithm.cs
  - UniverseSelectedRegressionAlgorithm.cs
  - UniverseSelectionDefinitionsAlgorithm.cs
  - UniverseSelectionRegressionAlgorithm.cs
  - UniverseSelectionSymbolCacheRemovalRegressionTest.cs
  - UniverseSharingSecurityDifferentSubscriptionRequestRegressionAlgorithm.cs
  - UniverseSharingSubscriptionRequestRegressionAlgorithm.cs
  - UniverseSharingSubscriptionTradableRegressionAlgorithm.cs
  - UniverseUnchangedRegressionAlgorithm.cs
  - UnregisterIndicatorRegressionAlgorithm.cs
  - UnsettledCashWhenQuoteCurrencyIsNotAccountCurrencyAlgorithm.cs
  - UpdateOrderLiveTestAlgorithm.cs
  - UpdateOrderRegressionAlgorithm.cs
  - UserDefinedUniverseAlgorithm.cs
  - VBaseSignalExportDemonstrationAlgorithm.cs
  - VolatilityModelsWithRawDataAlgorithm.cs
  - VolumeRenkoConsolidatorAlgorithm.cs
  - VolumeShareSlippageModelAlgorithm.cs
  - VolumeWeightedAveragePriceExecutionModelRegressionAlgorithm.cs
  - WarmUpAfterInitializeRegression.cs
  - WarmupAlgorithm.cs
  - WarmupConversionRatesRegressionAlgorithm.cs
  - WarmupDailyResolutionRegressionAlgorithm.cs
  - WarmupDataTypesBarCountWarmupRegressionAlgorithm.cs
  - WarmupDataTypesRegressionAlgorithm.cs
  - WarmupFutureRegressionAlgorithm.cs
  - WarmupFutureTimeSpanWarmupRegressionAlgorithm.cs
  - WarmupHistoryAlgorithm.cs
  - WarmupIndicatorRegressionAlgorithm.cs
  - WarmupLowerResolutionBarCountRegressionAlgorithm.cs
  - WarmupLowerResolutionBarCountSettingRegressionAlgorithm.cs
  - WarmupLowerResolutionOptionRegressionAlgorithm.cs
  - WarmupLowerResolutionSelectionRegressionAlgorithm.cs
  - WarmupLowerResolutionTimeSpanRegressionAlgorithm.cs
  - WarmupLowerResolutionTimeSpanSettingRegressionAlgorithm.cs
  - WarmupMinuteResolutionRegressionAlgorithm.cs
  - WarmupOptionRegressionAlgorithm.cs
  - WarmupOptionResolutionRegressionAlgorithm.cs
  - WarmupScheduledEventsRegressionAlgorithm.cs
  - WarmupScheduledEventsTimeSpanWarmupRegressionAlgorithm.cs
  - WarmupSelectionBarCountRegressionAlgorithm.cs
  - WarmupSelectionRegressionAlgorithm.cs
  - WarmupTrainRegressionAlgorithm.cs
  - WeeklyUniverseSelectionRegressionAlgorithm.cs
  - YearlyUniverseSelectionScheduleRegressionAlgorithm.cs
  - ZeroDTEIndexOptionsRegressionAlgorithm.cs
  - ZeroDTEOptionsRegressionAlgorithm.cs
  - ZeroFeeRegressionAlgorithm.cs
  - ZeroedBenchmarkRegressionAlgorithm.cs
- Algorithm.Framework/
  - Alphas/
  - Execution/
  - NotifiedSecurityChanges.cs
  - Portfolio/
  - Properties/
  - QuantConnect.Algorithm.Framework.csproj
  - Risk/
  - Selection/
- Algorithm.Python/
  - AccumulativeInsightPortfolioRegressionAlgorithm.py
  - AddAlphaModelAlgorithm.py
  - AddFutureOptionContractDataStreamingRegressionAlgorithm.py
  - AddFutureOptionSingleOptionChainSelectedInUniverseFilterRegressionAlgorithm.py
  - AddFutureUniverseSelectionModelRegressionAlgorithm.py
  - AddOptionContractExpiresRegressionAlgorithm.py
  - AddOptionContractFromUniverseRegressionAlgorithm.py
  - AddOptionUniverseSelectionModelRegressionAlgorithm.py
  - AddRemoveSecurityRegressionAlgorithm.py
  - AddRiskManagementAlgorithm.py
  - AddUniverseSelectionModelAlgorithm.py
  - AlgorithmModeAndDeploymentTargetAlgorithm.py
  - AllShortableSymbolsCoarseSelectionRegressionAlgorithm.py
  - Alphas/
  - AsynchronousUniverseRegressionAlgorithm.py
  - AutoRegressiveIntegratedMovingAverageRegressionAlgorithm.py
  - AuxiliaryDataHandlersRegressionAlgorithm.py
  - BaseFrameworkRegressionAlgorithm.py
  - BasicCSharpIntegrationTemplateAlgorithm.py
  - BasicSetAccountCurrencyAlgorithm.py
  - BasicSetAccountCurrencyWithAmountAlgorithm.py
  - BasicTemplateAlgorithm.py
  - BasicTemplateAxosAlgorithm.py
  - BasicTemplateCfdAlgorithm.py
  - BasicTemplateContinuousFutureAlgorithm.py
  - BasicTemplateContinuousFutureWithExtendedMarketAlgorithm.py
  - BasicTemplateCryptoAlgorithm.py
  - BasicTemplateCryptoFutureAlgorithm.py
  - BasicTemplateCryptoFutureHourlyAlgorithm.py
  - BasicTemplateDailyAlgorithm.py
  - BasicTemplateEurexFuturesAlgorithm.py
  - BasicTemplateFillForwardAlgorithm.py
  - BasicTemplateForexAlgorithm.py
  - BasicTemplateFrameworkAlgorithm.py
  - BasicTemplateFutureOptionAlgorithm.py
  - BasicTemplateFutureRolloverAlgorithm.py
  - BasicTemplateFuturesAlgorithm.py
  - BasicTemplateFuturesConsolidationAlgorithm.py
  - BasicTemplateFuturesDailyAlgorithm.py
  - BasicTemplateFuturesFrameworkAlgorithm.py
  - BasicTemplateFuturesFrameworkWithExtendedMarketAlgorithm.py
  - BasicTemplateFuturesHistoryAlgorithm.py
  - BasicTemplateFuturesHistoryWithExtendedMarketHoursAlgorithm.py
  - BasicTemplateFuturesHourlyAlgorithm.py
  - BasicTemplateFuturesWithExtendedMarketAlgorithm.py
  - BasicTemplateFuturesWithExtendedMarketDailyAlgorithm.py
  - BasicTemplateFuturesWithExtendedMarketHourlyAlgorithm.py
  - BasicTemplateIndexAlgorithm.py
  - BasicTemplateIndexDailyAlgorithm.py
  - BasicTemplateIndexOptionsAlgorithm.py
  - BasicTemplateIndiaAlgorithm.py
  - BasicTemplateIndiaIndexAlgorithm.py
  - BasicTemplateIntrinioEconomicData.py
  - BasicTemplateLibrary.py
  - BasicTemplateOptionEquityStrategyAlgorithm.py
  - BasicTemplateOptionStrategyAlgorithm.py
  - BasicTemplateOptionTradesAlgorithm.py
  - BasicTemplateOptionsAlgorithm.py
  - BasicTemplateOptionsConsolidationAlgorithm.py
  - BasicTemplateOptionsDailyAlgorithm.py
  - BasicTemplateOptionsFilterUniverseAlgorithm.py
  - BasicTemplateOptionsFrameworkAlgorithm.py
  - BasicTemplateOptionsHistoryAlgorithm.py
  - BasicTemplateOptionsHourlyAlgorithm.py
  - BasicTemplateOptionsPriceModel.py
  - BasicTemplateSPXWeeklyIndexOptionsAlgorithm.py
  - BasicTemplateTradableIndexAlgorithm.py
  - Benchmarks/
  - BlackLittermanPortfolioOptimizationFrameworkAlgorithm.py
  - BrokerageActivityEventHandlingAlgorithm.py
  - BrokerageModelAlgorithm.py
  - BubbleAlgorithm.py
  - BybitCryptoFuturesRegressionAlgorithm.py
  - BybitCryptoRegressionAlgorithm.py
  - BybitCustomDataCryptoRegressionAlgorithm.py
  - CallbackCommandRegressionAlgorithm.py
  - CanLiquidateWithOrderPropertiesRegressionAlgorithm.py
  - CapmAlphaRankingFrameworkAlgorithm.py
  - ClassicRangeConsolidatorAlgorithm.py
  - ClassicRangeConsolidatorWithTickAlgorithm.py
  - ClassicRenkoConsolidatorAlgorithm.py
  - CoarseFineAsyncUniverseRegressionAlgorithm.py
  - CoarseFineFundamentalComboAlgorithm.py
  - CoarseFineFundamentalRegressionAlgorithm.py
  - CoarseFineOptionUniverseChainRegressionAlgorithm.py
  - CoarseFundamentalTop3Algorithm.py
  - Collective2PortfolioSignalExportDemonstrationAlgorithm.py
  - Collective2SignalExportDemonstrationAlgorithm.py
  - ComboOrderTicketDemoAlgorithm.py
  - ComboOrdersFillModelAlgorithm.py
  - CompleteOrderTagUpdateAlgorithm.py
  - CompositeAlphaModelFrameworkAlgorithm.py
  - CompositeIndicatorWorksAsExpectedRegressionAlgorithm.py
  - CompositeRiskManagementModelFrameworkAlgorithm.py
  - ConfidenceWeightedFrameworkAlgorithm.py
  - ConsolidateDifferentTickTypesRegressionAlgorithm.py
  - ConsolidateHourBarsIntoDailyBarsRegressionAlgorithm.py
  - ConsolidateRegressionAlgorithm.py
  - ConsolidateWithSizeAttributeRegressionAlgorithm.py
  - ConsolidatorStartTimeRegressionAlgorithm.py
  - ConstituentsQC500GeneratorAlgorithm.py
  - ConstituentsUniverseRegressionAlgorithm.py
  - ContinuousFutureModelsConsistencyRegressionAlgorithm.py
  - ContinuousFutureRegressionAlgorithm.py
  - ConvertToFrameworkAlgorithm.py
  - CorrectConsolidatedBarTypeForTickTypesAlgorithm.py
  - CoveredAndProtectiveCallStrategiesAlgorithm.py
  - CoveredAndProtectivePutStrategiesAlgorithm.py
  - CrunchDAOSignalExportDemonstrationAlgorithm.py
  - CustomBenchmarkAlgorithm.py
  - CustomBenchmarkRegressionAlgorithm.py
  - CustomBrokerageModelRegressionAlgorithm.py
  - CustomBrokerageSideOrderHandlingRegressionAlgorithm.py
  - CustomBrokerageSideOrderHandlingRegressionPartialAlgorithm.py
  - CustomBuyingPowerModelAlgorithm.py
  - CustomChartingAlgorithm.py
  - CustomConsolidatorRegressionAlgorithm.py
  - CustomDataBenchmarkRegressionAlgorithm.py
  - CustomDataBitcoinAlgorithm.py
  - CustomDataIconicTypesAddDataRegressionAlgorithm.py
  - CustomDataIndicatorExtensionsAlgorithm.py
  - CustomDataLinkedIconicTypeAddDataCoarseSelectionRegressionAlgorithm.py
  - CustomDataLinkedIconicTypeAddDataOnSecuritiesChangedRegressionAlgorithm.py
  - CustomDataMultiFileObjectStoreRegressionAlgorithm.py
  - CustomDataNIFTYAlgorithm.py
  - CustomDataObjectStoreRegressionAlgorithm.py
  - CustomDataPropertiesRegressionAlgorithm.py
  - CustomDataRegressionAlgorithm.py
  - CustomDataSecurityCacheGetDataRegressionAlgorithm.py
  - CustomDataTypeHistoryAlgorithm.py
  - CustomDataUniverseAlgorithm.py
  - CustomDataUniverseRegressionAlgorithm.py
  - CustomDataUniverseScheduledRegressionAlgorithm.py
  - CustomDataUsingMapFileRegressionAlgorithm.py
  - CustomDataZippedObjectStoreRegressionAlgorithm.py
  - CustomIndicatorAlgorithm.py
  - CustomIndicatorWithExtensionAlgorithm.py
  - CustomMarginInterestRateModelAlgorithm.py
  - CustomModelsAlgorithm.py
  - CustomModelsPEP8Algorithm.py
  - CustomOptionAssignmentRegressionAlgorithm.py
  - CustomOptionExerciseModelRegressionAlgorithm.py
  - CustomOptionPriceModelRegressionAlgorithm.py
  - CustomPartialFillModelAlgorithm.py
  - CustomPortfolioOptimizerRegressionAlgorithm.py
  - CustomSecurityDataFilterRegressionAlgorithm.py
  - CustomSecurityInitializerAlgorithm.py
  - CustomSettlementModelRegressionAlgorithm.py
  - CustomShortableProviderRegressionAlgorithm.py
  - CustomSignalExportDemonstrationAlgorithm.py
  - CustomUniverseSelectionModelRegressionAlgorithm.py
  - CustomVolatilityModelAlgorithm.py
  - CustomWarmUpPeriodIndicatorAlgorithm.py
  - DailyAlgorithm.py
  - DataConsolidationAlgorithm.py
  - DefaultSchedulingSymbolRegressionAlgorithm.py
  - DelistingEventsAlgorithm.py
  - DescendingCustomDataObjectStoreRegressionAlgorithm.py
  - DisplacedMovingAverageRibbon.py
  - DividendAlgorithm.py
  - DropboxBaseDataUniverseSelectionAlgorithm.py
  - DropboxCoarseFineAlgorithm.py
  - DropboxUniverseSelectionAlgorithm.py
  - DynamicSecurityDataRegressionAlgorithm.py
  - ETFConstituentUniverseCompositeDelistingRegressionAlgorithm.py
  - ETFConstituentUniverseCompositeDelistingRegressionAlgorithmNoAddEquityETF.py
  - ETFConstituentUniverseFilterFunctionRegressionAlgorithm.py
  - ETFConstituentUniverseFrameworkRegressionAlgorithm.py
  - ETFConstituentUniverseMappedCompositeRegressionAlgorithm.py
  - ETFConstituentUniverseRSIAlphaModelAlgorithm.py
  - ETFConstituentsFrameworkAlgorithm.py
  - ETFConstituentsFrameworkWithDifferentSelectionModelAlgorithm.py
  - ETFGlobalRotationAlgorithm.py
  - EmaCrossAlphaModelFrameworkRegressionAlgorithm.py
  - EmaCrossFuturesFrontMonthAlgorithm.py
  - EmaCrossUniverseSelectionAlgorithm.py
  - EmaCrossUniverseSelectionFrameworkAlgorithm.py
  - ExecutionModelOrderEventsRegressionAlgorithm.py
  - ExpiryHelperAlphaModelFrameworkAlgorithm.py
  - ExtendedMarketTradingRegressionAlgorithm.py
  - FilterUniverseRegressionAlgorithm.py
  - FilteredIdentityAlgorithm.py
  - FinancialAdvisorDemoAlgorithm.py
  - FineFundamentalFilteredUniverseRegressionAlgorithm.py
  - ForwardDataOnlyFillModelAlgorithm.py
  - FractionalQuantityRegressionAlgorithm.py
  - FuncRiskFreeRateInterestRateModelWithPythonLambda.py
  - FundamentalCustomSelectionTimeRegressionAlgorithm.py
  - FundamentalRegressionAlgorithm.py
  - FundamentalUniverseSelectionAlgorithm.py
  - FundamentalUniverseSelectionRegressionAlgorithm.py
  - FutureContractsExtendedMarketHoursRegressionAlgorithm.py
  - FutureOptionBuySellCallIntradayRegressionAlgorithm.py
  - FutureOptionCallITMExpiryRegressionAlgorithm.py
  - FutureOptionCallOTMExpiryRegressionAlgorithm.py
  - FutureOptionChainFullDataRegressionAlgorithm.py
  - FutureOptionChainsMultipleFullDataRegressionAlgorithm.py
  - FutureOptionContinuousFutureRegressionAlgorithm.py
  - FutureOptionDailyRegressionAlgorithm.py
  - FutureOptionHourlyRegressionAlgorithm.py
  - FutureOptionMultipleContractsInDifferentContractMonthsWithSameUnderlyingFutureRegressionAlgorithm.py
  - FutureOptionPutITMExpiryRegressionAlgorithm.py
  - FutureOptionPutOTMExpiryRegressionAlgorithm.py
  - FutureOptionShortCallITMExpiryRegressionAlgorithm.py
  - FutureOptionShortCallOTMExpiryRegressionAlgorithm.py
  - FutureOptionShortPutITMExpiryRegressionAlgorithm.py
  - FutureOptionShortPutOTMExpiryRegressionAlgorithm.py
  - FutureOptionWithFutureFilterRegressionAlgorithm.py
  - FutureStopMarketOrderOnExtendedHoursRegressionAlgorithm.py
  - FutureUniverseHistoryRegressionAlgorithm.py
  - FuturesAndFuturesOptionsExpiryTimeAndLiquidationRegressionAlgorithm.py
  - FuturesChainFullDataRegressionAlgorithm.py
  - FuturesChainsMultipleFullDataRegressionAlgorithm.py
  - FuturesExtendedMarketHoursRegressionAlgorithm.py
  - FuturesMomentumAlgorithm.py
  - G10CurrencySelectionModelFrameworkAlgorithm.py
  - GetParameterRegressionAlgorithm.py
  - HistoricalReturnsAlphaModelFrameworkRegressionAlgorithm.py
  - HistoryAlgorithm.py
  - HistoryAuxiliaryDataRegressionAlgorithm.py
  - HistoryTickRegressionAlgorithm.py
  - HistoryWithCustomDataSourceRegressionAlgorithm.py
  - HistoryWithDifferentContinuousContractDepthOffsetsRegressionAlgorithm.py
  - HistoryWithDifferentDataMappingModeRegressionAlgorithm.py
  - HistoryWithDifferentDataNormalizationModeRegressionAlgorithm.py
  - HourReverseSplitRegressionAlgorithm.py
  - HourSplitRegressionAlgorithm.py
  - ImmediateExecutionModelWorksWithBinanceFeeModel.py
  - InceptionDateSelectionRegressionAlgorithm.py
  - IndexOptionBearCallSpreadAlgorithm.py
  - IndexOptionBearPutSpreadAlgorithm.py
  - IndexOptionBullCallSpreadAlgorithm.py
  - IndexOptionBullPutSpreadAlgorithm.py
  - IndexOptionBuySellCallIntradayRegressionAlgorithm.py
  - IndexOptionCallButterflyAlgorithm.py
  - IndexOptionCallCalendarSpreadAlgorithm.py
  - IndexOptionCallITMExpiryRegressionAlgorithm.py
  - IndexOptionCallITMGreeksExpiryRegressionAlgorithm.py
  - IndexOptionCallOTMExpiryRegressionAlgorithm.py
  - IndexOptionChainApisConsistencyRegressionAlgorithm.py
  - IndexOptionIronCondorAlgorithm.py
  - IndexOptionModelsConsistencyRegressionAlgorithm.py
  - IndexOptionPutButterflyAlgorithm.py
  - IndexOptionPutCalendarSpreadAlgorithm.py
  - IndexOptionPutITMExpiryRegressionAlgorithm.py
  - IndexOptionPutOTMExpiryRegressionAlgorithm.py
  - IndexOptionShortCallITMExpiryRegressionAlgorithm.py
  - IndexOptionShortCallOTMExpiryRegressionAlgorithm.py
  - IndexOptionShortPutITMExpiryRegressionAlgorithm.py
  - IndexOptionShortPutOTMExpiryRegressionAlgorithm.py
  - IndiaDataRegressionAlgorithm.py
  - IndicatorExtensionsSMAWithCustomIndicatorsRegressionAlgorithm.py
  - IndicatorHistoryAlgorithm.py
  - IndicatorHistoryRegressionAlgorithm.py
  - IndicatorSelectorsWorkWithDifferentOptions.py
  - IndicatorSuiteAlgorithm.py
  - IndicatorWarmupAlgorithm.py
  - IndicatorWithRenkoBarsRegressionAlgorithm.py
  - IndustryStandardSecurityIdentifiersRegressionAlgorithm.py
  - InsightScoringRegressionAlgorithm.py
  - InsightTagAlphaRegressionAlgorithm.py
  - InsightWeightingFrameworkAlgorithm.py
  - IronCondorStrategyAlgorithm.py
  - KerasNeuralNetworkAlgorithm.py
  - LimitFillRegressionAlgorithm.py
  - LimitIfTouchedAsyncRegressionAlgorithm.py
  - LimitIfTouchedRegressionAlgorithm.py
  - LiquidETFUniverseFrameworkAlgorithm.py
  - LiveFeaturesAlgorithm.py
  - LongAndShortButterflyCallStrategiesAlgorithm.py
  - LongAndShortButterflyPutStrategiesAlgorithm.py
  - LongAndShortCallCalendarSpreadStrategiesAlgorithm.py
  - LongAndShortPutCalendarSpreadStrategiesAlgorithm.py
  - LongAndShortStraddleStrategiesAlgorithm.py
  - LongAndShortStrangleStrategiesAlgorithm.py
  - LongOnlyAlphaStreamAlgorithm.py
  - MACDTrendAlgorithm.py
  - MacdAlphaModelFrameworkRegressionAlgorithm.py
  - ManuallyRemovedConsolidatorsAlgorithm.py
  - ManuallySetMarketHoursAndSymbolPropertiesDatabaseEntriesAlgorithm.py
  - MarginCallEventsAlgorithm.py
  - MarketImpactSlippageModelRegressionAlgorithm.py
  - MarketOnCloseOrderBufferExtendedMarketHoursRegressionAlgorithm.py
  - MarketOnCloseOrderBufferRegressionAlgorithm.py
  - MarketOnOpenOnCloseAlgorithm.py
  - MaximumDrawdownPercentPerSecurityFrameworkRegressionAlgorithm.py
  - MaximumDrawdownPercentPortfolioFrameworkRegressionAlgorithm.py
  - MaximumSectorExposureRiskManagementModelFrameworkRegressionAlgorithm.py
  - MaximumUnrealizedProfitPercentPerSecurityFrameworkRegressionAlgorithm.py
  - MeanReversionPortfolioAlgorithm.py
  - MeanVarianceOptimizationFrameworkAlgorithm.py
  - MovingAverageCrossAlgorithm.py
  - MultipleSymbolConsolidationAlgorithm.py
  - NLTKSentimentTradingAlgorithm.py
  - NakedCallStrategyAlgorithm.py
  - NakedPutStrategyAlgorithm.py
  - NamedArgumentsRegression.py
  - NoUniverseSelectorRegressionAlgorithm.py
  - NullBuyingPowerOptionBullCallSpreadAlgorithm.py
  - NullMarginMultipleOrdersRegressionAlgorithm.py
  - NullOptionAssignmentRegressionAlgorithm.py
  - NumeraiSignalExportDemonstrationAlgorithm.py
  - ObjectStoreExampleAlgorithm.py
  - OnEndOfDayRegressionAlgorithm.py
  - OnWarmupFinishedNoWarmup.py
  - OnWarmupFinishedRegressionAlgorithm.py
  - OpenInterestFuturesRegressionAlgorithm.py
  - OptionAssignmentRegressionAlgorithm.py
  - OptionChainApisConsistencyRegressionAlgorithm.py
  - OptionChainConsistencyRegressionAlgorithm.py
  - OptionChainFullDataRegressionAlgorithm.py
  - OptionChainIncludeWeeklysByDefaultRegressionAlgorithm.py
  - OptionChainProviderAlgorithm.py
  - OptionChainedUniverseSelectionModelRegressionAlgorithm.py
  - OptionChainsMultipleFullDataRegressionAlgorithm.py
  - OptionDataNullReferenceRegressionAlgorithm.py
  - OptionExerciseAssignRegressionAlgorithm.py
  - OptionIndicatorsMirrorContractsRegressionAlgorithm.py
  - OptionIndicatorsRegressionAlgorithm.py
  - OptionModelsConsistencyRegressionAlgorithm.py
  - OptionOpenInterestRegressionAlgorithm.py
  - OptionPriceModelForOptionStylesBaseRegressionAlgorithm.py
  - OptionPriceModelForSupportedAmericanOptionRegressionAlgorithm.py
  - OptionPriceModelForSupportedAmericanOptionTimeSpanWarmupRegressionAlgorithm.py
  - OptionPriceModelForSupportedEuropeanOptionRegressionAlgorithm.py
  - OptionPriceModelForSupportedEuropeanOptionTimeSpanWarmupRegressionAlgorithm.py
  - OptionPriceModelForUnsupportedAmericanOptionRegressionAlgorithm.py
  - OptionPriceModelForUnsupportedAmericanOptionTimeSpanWarmupRegressionAlgorithm.py
  - OptionPriceModelForUnsupportedEuropeanOptionRegressionAlgorithm.py
  - OptionPriceModelForUnsupportedEuropeanOptionTimeSpanWarmupRegressionAlgorithm.py
  - OptionRenameRegressionAlgorithm.py
  - OptionSplitRegressionAlgorithm.py
  - OptionStrategyFactoryMethodsBaseAlgorithm.py
  - OptionUniverseFilterGreeksRegressionAlgorithm.py
  - OptionUniverseFilterGreeksShortcutsRegressionAlgorithm.py
  - OptionUniverseFilterOptionsDataRegressionAlgorithm.py
  - OptionUniverseHistoryRegressionAlgorithm.py
  - OrderTicketAssignmentDemoAlgorithm.py
  - OrderTicketDemoAlgorithm.py
  - PEP8StyleBasicAlgorithm.py
  - PandasDataFrameFromMultipleTickTypeTickHistoryRegressionAlgorithm.py
  - PandasDataFrameHistoryAlgorithm.py
  - ParameterizedAlgorithm.py
  - PearsonCorrelationPairsTradingAlphaModelFrameworkAlgorithm.py
  - PeriodBasedHistoryRequestNotAllowedWithTickResolutionRegressionAlgorithm.py
  - PersistentCustomDataUniverseRegressionAlgorithm.py
  - PortfolioRebalanceOnCustomFuncRegressionAlgorithm.py
  - PortfolioRebalanceOnDateRulesRegressionAlgorithm.py
  - PortfolioTargetTagsRegressionAlgorithm.py
  - Properties/
  - PythonAlgorithm.cs
  - PythonDictionaryFeatureRegressionAlgorithm.py
  - PytorchNeuralNetworkAlgorithm.py
  - QLOptionPricingModelRegressionAlgorithm.py
  - QuantConnect.Algorithm.Python.csproj
  - QuantConnect.Algorithm.PythonTools.pyproj
  - QuitAfterInitializationRegressionAlgorithm.py
  - QuitInInitializationRegressionAlgorithm.py
  - RangeConsolidatorAlgorithm.py
  - RangeConsolidatorWithTickAlgorithm.py
  - RawDataRegressionAlgorithm.py
  - RawPricesCoarseUniverseAlgorithm.py
  - RawPricesUniverseRegressionAlgorithm.py
  - RegisterIndicatorRegressionAlgorithm.py
  - RegressionAlgorithm.py
  - RegressionChannelAlgorithm.py
  - RiskParityPortfolioAlgorithm.py
  - RollingWindowAlgorithm.py
  - RsiAlphaModelFrameworkRegressionAlgorithm.py
  - ScheduledEventsAlgorithm.py
  - ScheduledQueuingAlgorithm.py
  - ScheduledUniverseRegressionAlgorithm.py
  - ScheduledUniverseSelectionModelRegressionAlgorithm.py
  - ScikitLearnLinearRegressionAlgorithm.py
  - SectorExposureRiskFrameworkAlgorithm.py
  - SectorWeightingFrameworkAlgorithm.py
  - SecurityCustomPropertiesAlgorithm.py
  - SecurityDynamicPropertyPythonClassAlgorithm.py
  - SecuritySeederRegressionAlgorithm.py
  - SecuritySessionRegressionAlgorithm.py
  - SecuritySessionWithChangeOfResolutionRegressionAlgorithm.py
  - SecuritySessionWithFuturesRegressionAlgorithm.py
  - SecurityToSymbolRegressionAlgorithm.py
  - SelectUniverseSymbolsFromIDRegressionAlgorithm.py
  - SetCustomSettlementModelRegressionAlgorithm.py
  - SetEquityDataNormalizationModeOnAddEquity.py
  - SetHoldingsAsyncRegressionAlgorithm.py
  - SetHoldingsLiquidateExistingHoldingsMultipleTargetsRegressionAlgorithm.py
  - SetHoldingsMultipleTargetsRegressionAlgorithm.py
  - SetHoldingsRegressionAlgorithm.py
  - ShortInterestFeeRegressionAlgorithm.py
  - ShortableProviderOrdersRejectedRegressionAlgorithm.py
  - SliceGetByTypeRegressionAlgorithm.py
  - SmaCrossUniverseSelectionAlgorithm.py
  - SpreadExecutionModelRegressionAlgorithm.py
  - StableCoinsRegressionAlgorithm.py
  - StandardDeviationExecutionModelRegressionAlgorithm.py
  - StatisticsResultsAlgorithm.py
  - StochasticIndicatorWarmsUpProperlyRegressionAlgorithm.py
  - StopLimitOrderAsyncRegressionAlgorithm.py
  - StopLimitOrderRegressionAlgorithm.py
  - StringToSymbolImplicitConversionRegressionAlgorithm.py
  - TalibIndicatorsAlgorithm.py
  - TensorFlowNeuralNetworkAlgorithm.py
  - TickDataFilteringAlgorithm.py
  - TickHistoryRequestWithoutTickSubscriptionRegressionAlgorithm.py
  - TiingoPriceAlgorithm.py
  - TimeInForceAlgorithm.py
  - TrailingStopOrderAsyncRegressionAlgorithm.py
  - TrailingStopOrderRegressionAlgorithm.py
  - TrailingStopRiskFrameworkRegressionAlgorithm.py
  - TrainingExampleAlgorithm.py
  - TrainingInitializeRegressionAlgorithm.py
  - TwoLegCurrencyConversionRegressionAlgorithm.py
  - UniverseOnlyRegressionAlgorithm.py
  - UniverseSelectedRegressionAlgorithm.py
  - UniverseSelectionDefinitionsAlgorithm.py
  - UniverseSelectionRegressionAlgorithm.py
  - UniverseUnchangedRegressionAlgorithm.py
  - UnregisterIndicatorRegressionAlgorithm.py
  - UpdateOrderRegressionAlgorithm.py
  - UserDefinedUniverseAlgorithm.py
  - VBaseSignalExportDemonstrationAlgorithm.py
  - VolumeRenkoConsolidatorAlgorithm.py
  - VolumeShareSlippageModelAlgorithm.py
  - VolumeWeightedAveragePriceExecutionModelRegressionAlgorithm.py
  - WarmupAlgorithm.py
  - WarmupHistoryAlgorithm.py
  - WeeklyUniverseSelectionRegressionAlgorithm.py
  - ZeroedBenchmarkRegressionAlgorithm.py
  - build.bat
  - build.sh
  - main.py
  - readme.md
- Algorithm/
  - Alphas/
  - CandlestickPatterns.cs
  - ConstituentUniverseDefinitions.cs
  - DollarVolumeUniverseDefinitions.cs
  - Execution/
  - INotifiedSecurityChanges.cs
  - Portfolio/
  - Properties/
  - QCAlgorithm.Framework.Python.cs
  - QCAlgorithm.Framework.cs
  - QCAlgorithm.History.cs
  - QCAlgorithm.Indicators.cs
  - QCAlgorithm.Plotting.cs
  - QCAlgorithm.Python.cs
  - QCAlgorithm.Trading.cs
  - QCAlgorithm.Universe.cs
  - QCAlgorithm.cs
  - QuantConnect.Algorithm.csproj
  - Risk/
  - Selection/
  - UniverseDefinitions.cs
- AlgorithmFactory/
  - DebuggerHelper.cs
  - Loader.cs
  - Properties/
  - Python/
  - QuantConnect.AlgorithmFactory.csproj
- Api/
  - Api.cs
  - ApiConnection.cs
  - ApiUtils.cs
  - Properties/
  - QuantConnect.Api.csproj
- Brokerages/
  - Authentication/
  - Backtesting/
  - BaseWebsocketsBrokerage.cs
  - BestBidAskUpdatedEventArgs.cs
  - Brokerage.cs
  - BrokerageConcurrentMessageHandler.cs
  - BrokerageException.cs
  - BrokerageFactory.cs
  - BrokerageMultiWebSocketEntry.cs
  - BrokerageMultiWebSocketSubscriptionManager.cs
  - CrossZero/
  - DefaultConnectionHandler.cs
  - DefaultOrderBook.cs
  - IConnectionHandler.cs
  - IOrderBookUpdater.cs
  - ISymbolMapper.cs
  - IWebSocket.cs
  - LevelOneOrderBook/
  - Paper/
  - Properties/
  - QuantConnect.Brokerages.csproj
  - QuantConnect.Brokerages.csproj.DotSettings
  - SymbolPropertiesDatabaseSymbolMapper.cs
  - WebSocketClientWrapper.cs
  - WebSocketCloseData.cs
  - WebSocketError.cs
  - WebSocketMessage.cs
- CONTRIBUTING.md
- Common/
  - Algorithm/
  - AlgorithmConfiguration.cs
  - AlgorithmImports.py
  - AlgorithmSettings.cs
  - AlgorithmUtils.cs
  - Analysis.cs
  - Api/
  - BaseSeries.cs
  - Benchmarks/
  - BinaryComparison.cs
  - BinaryComparisonExtensions.cs
  - Brokerages/
  - Candlestick.cs
  - CandlestickSeries.cs
  - CapacityEstimate.cs
  - Chart.cs
  - ChartPoint.cs
  - ChartSeriesJsonConverter.cs
  - Commands/
  - Country.cs
  - Currencies.cs
  - Data/
  - DataDownloaderGetParameters.cs
  - DataMonitorReport.cs
  - DataProviderEvents.cs
  - DataUniverseDownloaderGetParameters.cs
  - DefaultConverter.cs
  - DocumentationAttribute.cs
  - Exceptions/
  - Exchange.cs
  - Expiry.cs
  - ExtendedDictionary.cs
  - Extensions.cs
  - Field.cs
  - FileExtension.cs
  - Global.cs
  - Globals.cs
  - IDataDownloader.cs
  - IIsolatorLimitResultProvider.cs
  - ISeriesPoint.cs
  - ITimeProvider.cs
  - Indicators/
  - Interfaces/
  - Isolator.cs
  - IsolatorLimitResult.cs
  - IsolatorLimitResultProvider.cs
  - LocalTimeKeeper.cs
  - Market.cs
  - Messages/
  - Notifications/
  - OS.cs
  - Optimizer/
  - Orders/
  - Packets/
  - PandasMapper.py
  - Parameters/
  - Parse.cs
  - Properties/
  - Python/
  - QuantConnect.csproj
  - RealTimeProvider.cs
  - RealTimeSynchronizedTimer.cs
  - RegressionTestException.cs
  - Result.cs
  - ScatterChartPoint.cs
  - ScatterChartPointJsonConverter.cs
  - Scheduling/
  - Securities/
  - SecurityIdentifier.cs
  - Series.cs
  - SeriesSampler.cs
  - Statistics/
  - Storage/
  - StringExtensions.cs
  - StubsAvoidImplicitsAttribute.cs
  - StubsIgnoreAttribute.cs
  - Symbol.cs
  - SymbolCache.cs
  - SymbolCapacity.cs
  - SymbolJsonConverter.cs
  - SymbolRepresentation.cs
  - SymbolValueJsonConverter.cs
  - Time.cs
  - TimeKeeper.cs
  - TimeUpdatedEventArgs.cs
  - TimeZoneOffsetProvider.cs
  - TimeZones.cs
  - TradingCalendar.cs
  - TradingDay.cs
  - Util/
- Compression/
  - Compression.cs
  - Properties/
  - QuantConnect.Compression.csproj
  - ZipStreamWriter.cs
- Configuration/
  - ApplicationParser.cs
  - CommandLineOption.cs
  - Config.cs
  - LeanArgumentParser.cs
  - OptimizerArgumentParser.cs
  - Properties/
  - QuantConnect.Configuration.csproj
  - ReportArgumentParser.cs
  - ToolboxArgumentParser.cs
- Data/
  - alternative/
  - cfd/
  - crypto/
  - cryptofuture/
  - equity/
  - forex/
  - future/
  - futureoption/
  - index/
  - indexoption/
  - market-hours/
  - option/
  - readme.md
  - symbol-properties/
- Dockerfile
- DockerfileJupyter
- DockerfileLeanFoundation
- DockerfileLeanFoundationARM
- Documentation/
  - 1-Overview-Simple.jpg
  - 2-Overview-Detailed-New.png
  - 2-Overview-Detailed.jpg
  - 3-Initializing Algorithms.jpg
  - 4-Security Object.jpg
  - 5-QCAlgorithm-IAlgorithm.jpg
  - 6-QCAlgorithm-Portfolio.jpg
  - logo.white.small.png
  - readme.md
- DownloaderDataProvider/
  - DownloaderDataProviderArgumentParser.cs
  - Models/
  - Program.cs
  - QuantConnect.DownloaderDataProvider.Launcher.csproj
  - config.example.json
- Engine/
  - AlgorithmManager.cs
  - AlgorithmTimeLimitManager.cs
  - DataFeeds/
  - Engine.cs
  - HistoricalData/
  - Initializer.cs
  - LeanEngineAlgorithmHandlers.cs
  - LeanEngineSystemHandlers.cs
  - Properties/
  - QuantConnect.Lean.Engine.csproj
  - RealTime/
  - Results/
  - Server/
  - Setup/
  - Storage/
  - TransactionHandlers/
- Indicators/
  - AbsolutePriceOscillator.cs
  - AccelerationBands.cs
  - AccumulationDistribution.cs
  - AccumulationDistributionOscillator.cs
  - AdvanceDeclineDifference.cs
  - AdvanceDeclineIndicator.cs
  - AdvanceDeclineRatio.cs
  - AdvanceDeclineVolumeRatio.cs
  - Alpha.cs
  - ArmsIndex.cs
  - ArnaudLegouxMovingAverage.cs
  - AroonOscillator.cs
  - AugenPriceSpike.cs
  - AutoRegressiveIntegratedMovingAverage.cs
  - AverageDirectionalIndex.cs
  - AverageDirectionalMovementIndexRating.cs
  - AverageRange.cs
  - AverageTrueRange.cs
  - AwesomeOscillator.cs
  - BalanceOfPower.cs
  - BarIndicator.cs
  - Beta.cs
  - BollingerBands.cs
  - CandlestickPatterns/
  - ChaikinMoneyFlow.cs
  - ChaikinOscillator.cs
  - ChandeKrollStop.cs
  - ChandeMomentumOscillator.cs
  - ChoppinessIndex.cs
  - CommodityChannelIndex.cs
  - CompositeIndicator.cs
  - ConnorsRelativeStrengthIndex.cs
  - ConstantIndicator.cs
  - CoppockCurve.cs
  - Correlation.cs
  - CorrelationType.cs
  - Covariance.cs
  - DeMarkerIndicator.cs
  - Delay.cs
  - Delta.cs
  - DerivativeOscillator.cs
  - DetrendedPriceOscillator.cs
  - DonchianChannel.cs
  - DoubleExponentialMovingAverage.cs
  - DualSymbolIndicator.cs
  - EaseOfMovementValue.cs
  - ExponentialMovingAverage.cs
  - FilteredIdentity.cs
  - FisherTransform.cs
  - ForceIndex.cs
  - FractalAdaptiveMovingAverage.cs
  - FunctionalIndicator.cs
  - Gamma.cs
  - GreeksIndicators.cs
  - HeikinAshi.cs
  - HilbertTransform.cs
  - HullMovingAverage.cs
  - HurstExponent.cs
  - IchimokuKinkoHyo.cs
  - Identity.cs
  - ImpliedVolatility.cs
  - Indicator.cs
  - IndicatorBase.Operators.cs
  - IndicatorBase.cs
  - IndicatorBasedOptionPriceModel.cs
  - IndicatorBasedOptionPriceModelProvider.cs
  - IndicatorExtensions.cs
  - IndicatorResult.cs
  - IndicatorStatus.cs
  - InternalBarStrength.cs
  - IntradayVwap.cs
  - KaufmanAdaptiveMovingAverage.cs
  - KaufmanEfficiencyRatio.cs
  - KeltnerChannels.cs
  - KlingerVolumeOscillator.cs
  - KnowSureThing.cs
  - LeastSquaresMovingAverage.cs
  - LinearWeightedMovingAverage.cs
  - LogReturn.cs
  - MarketProfile.cs
  - MassIndex.cs
  - Maximum.cs
  - McClellanOscillator.cs
  - McClellanSummationIndex.cs
  - McGinleyDynamic.cs
  - MeanAbsoluteDeviation.cs
  - MesaAdaptiveMovingAverage.cs
  - MidPoint.cs
  - MidPrice.cs
  - Minimum.cs
  - Momentum.cs
  - MomentumPercent.cs
  - Momersion.cs
  - MomersionIndicator.cs
  - MoneyFlowIndex.cs
  - MovingAverageConvergenceDivergence.cs
  - MovingAverageType.cs
  - MovingAverageTypeExtensions.cs
  - MultiSymbolIndicator.cs
  - NewHighsNewLows.cs
  - NewHighsNewLowsVolume.cs
  - NormalizedAverageTrueRange.cs
  - OnBalanceVolume.cs
  - OptionGreekIndicatorBase.cs
  - OptionGreekIndicatorsHelper.cs
  - OptionIndicatorBase.cs
  - ParabolicStopAndReverse.cs
  - ParabolicStopAndReverseExtended.cs
  - PercentagePriceOscillator.cs
  - PivotPointsHighLow.cs
  - PremierStochasticOscillator.cs
  - Properties/
  - PythonIndicator.cs
  - QuantConnect.Indicators.csproj
  - RateOfChange.cs
  - RateOfChangePercent.cs
  - RateOfChangeRatio.cs
  - RegressionChannel.cs
  - RelativeDailyVolume.cs
  - RelativeMovingAverage.cs
  - RelativeStrengthIndex.cs
  - RelativeVigorIndex.cs
  - RelativeVigorIndexSignal.cs
  - ResetCompositeIndicator.cs
  - Rho.cs
  - RogersSatchellVolatility.cs
  - SchaffTrendCycle.cs
  - SharpeRatio.cs
  - SimpleMovingAverage.cs
  - SmoothedOnBalanceVolume.cs
  - SortinoRatio.cs
  - SqueezeMomentum.cs
  - StandardDeviation.cs
  - Stochastic.cs
  - StochasticRelativeStrengthIndex.cs
  - Sum.cs
  - SuperTrend.cs
  - SwissArmyKnife.cs
  - T3MovingAverage.cs
  - TargetDownsideDeviation.cs
  - Theta.cs
  - TimeProfile.cs
  - TimeSeriesForecast.cs
  - TimeSeriesIndicator.cs
  - TomDemarkSequential.cs
  - TradeBarIndicator.cs
  - TriangularMovingAverage.cs
  - TripleExponentialMovingAverage.cs
  - Trix.cs
  - TrueRange.cs
  - TrueStrengthIndex.cs
  - UltimateOscillator.cs
  - ValueAtRisk.cs
  - VariableIndexDynamicAverage.cs
  - Variance.cs
  - Vega.cs
  - VolumeProfile.cs
  - VolumeWeightedAveragePriceIndicator.cs
  - VolumeWeightedMovingAverage.cs
  - Vortex.cs
  - WilderAccumulativeSwingIndex.cs
  - WilderMovingAverage.cs
  - WilderSwingIndex.cs
  - WilliamsPercentR.cs
  - WindowIdentity.cs
  - WindowIndicator.cs
  - ZeroLagExponentialMovingAverage.cs
  - ZigZag.cs
- LICENSE
- Launcher/
  - Program.cs
  - Properties/
  - QuantConnect.Lean.Launcher.csproj
  - config.json
- LocalPackages/
  - readme.md
- Logging/
  - CompositeLogHandler.cs
  - ConsoleErrorLogHandler.cs
  - ConsoleLogHandler.cs
  - FileLogHandler.cs
  - FunctionalLogHandler.cs
  - ILogHandler.cs
  - ILogHandlerExtensions.cs
  - Log.cs
  - LogEntry.cs
  - LogType.cs
  - Properties/
  - QuantConnect.Logging.csproj
  - QueueLogHandler.cs
  - RegressionFileLogHandler.cs
  - WhoCalledMe.cs
- Messaging/
  - EventMessagingHandler.cs
  - Messaging.cs
  - Properties/
  - QuantConnect.Messaging.csproj
  - StreamingMessageHandler.cs
- Optimizer.Launcher/
  - ConsoleLeanOptimizer.cs
  - Program.cs
  - Properties/
  - QuantConnect.Optimizer.Launcher.csproj
  - config.example.json
- Optimizer/
  - LeanOptimizer.cs
  - OptimizationNodePacket.cs
  - OptimizationResult.cs
  - Parameters/
  - Properties/
  - QuantConnect.Optimizer.csproj
  - Strategies/
- QuantConnect.Lean.sln
- QuantConnect.Lean.sln.DotSettings
- Queues/
  - JobQueue.cs
  - Properties/
  - QuantConnect.Queues.csproj
- Report/
  - Crisis.cs
  - CrisisEvent.cs
  - DeedleUtil.cs
  - DrawdownCollection.cs
  - DrawdownPeriod.cs
  - Metrics.cs
  - NullResultValueTypeJsonConverter.cs
  - OrderTypeNormalizingJsonConverter.cs
  - PointInTimePortfolio.cs
  - PortfolioLooper/
  - Program.cs
  - Properties/
  - QuantConnect.Report.csproj
  - Report.cs
  - ReportChartTests.py
  - ReportCharts.py
  - ReportElements/
  - ReportKey.cs
  - ResultsUtil.cs
  - Rolling.cs
  - config.example.json
  - css/
  - template.html
- Research/
  - BasicCSharpQuantBookTemplate.ipynb
  - BasicQuantBookTemplate.ipynb
  - FutureHistory.cs
  - Initialize.csx
  - KitchenSinkCSharpQuantBookTemplate.ipynb
  - KitchenSinkQuantBookTemplate.ipynb
  - OptionHistory.cs
  - Properties/
  - QuantBook.cs
  - QuantConnect.Research.csproj
  - QuantConnect.csx
  - docker.cfg
  - readme.md
  - start.py
- Tests/
  - Algorithm/
  - AlgorithmFactory/
  - AlgorithmRunner.cs
  - AlgorithmRunnerResults.cs
  - Api/
  - AssemblyInitialize.cs
  - Brokerages/
  - Common/
  - Compression/
  - Configuration/
  - DownloaderDataProvider/
  - Engine/
  - Indicators/
  - JobQueueTests.cs
  - Logging/
  - Messaging/
  - NUnitLogHandler.cs
  - Optimizer/
  - Properties/
  - Python/
  - QuantConnect.Tests.csproj
  - RegressionAlgorithms/
  - RegressionTestMessageHandler.cs
  - RegressionTests.cs
  - Report/
  - Research/
  - ResearchRegressionTests.cs
  - Symbols.cs
  - TestData/
  - TestExtensions.cs
  - TestGlobals.cs
  - TestProcess.cs
  - ToolBox/
  - readme.md
- ToolBox/
  - AlgoSeekFuturesConverter/
  - Bz2StreamProvider.cs
  - CoarseUniverseGenerator/
  - ConsolidatorDataProcessor.cs
  - CsvDataProcessor.cs
  - ExchangeInfoUpdater.cs
  - FactorFileGenerator.cs
  - FileStreamProvider.cs
  - FilteredDataProcessor.cs
  - GzipStreamProvider.cs
  - IDataProcessor.cs
  - IExchangeInfoDownloader.cs
  - IStreamParser.cs
  - IStreamProvider.cs
  - KaikoDataConverter/
  - LazyStreamWriter.cs
  - LeanDataReader.cs
  - LeanInstrument.cs
  - LeanParser.cs
  - PipeDataProcessor.cs
  - Program.cs
  - Properties/
  - QuantConnect.ToolBox.csproj
  - README.md
  - RandomDataGenerator/
  - RawFileProcessor.cs
  - TemporaryPathProvider.cs
  - TickAggregator.cs
  - ZipStreamProvider.cs
- ci_build_stubs.sh
- compare_benchmarks.py
- find_datasource_repos.py
- google9161359af9633398.html
- lean.ico
- mypy.ini
- readme.md
- rebase_organization_branches.sh
- run_benchmarks.py
- run_syntax_check.py
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributor's Guide

Welcome and thank you for your interest in contributing to the QuantConnect Lean open source project.  This document aims to describe the preferred workflow contributors should follow when contributing new source code to the project. This Git workflow is inspired greatly by the [irON-Parsers Contributors Guide](https://github.com/structureddynamics/irON-Parsers/wiki/Collaboration%3A-git-development-workflow).

# Contributing

## Who is a Collaborator?

A collaborator is someone with write access to the QuantConnect Lean repository. Collaborators merge pull requests from contributors.

## Who is a Contributor?

A contributor can be anyone! It could be you. Continue reading this section if you wish to get involved and contribute back to the QuantConnect Lean open source project!

## Code Style and Testing

Code reviewers will be expecting to see code that follows Microsoft's C# guidelines. There are a few resources available [here](https://msdn.microsoft.com/en-us/library/czefa0ke(VS.71).aspx) and [here](https://msdn.microsoft.com/en-us/library/ff926074.aspx).

As a point of consistency, we use soft tabs of four spaces to ensure files render correctly in everyone's environment/diff tools.

All pull requests must be accompanied by unit tests. If it is a new feature, the tests should highlight expected use cases as well as edge cases, if applicable. If it is a bugfix, there should be tests that expose the bug in question.

## Guidelines for Framework Modules Contributions

Contributions of [Algorithm Framework](https://www.quantconnect.com/docs/algorithm-framework/overview) Modules needs to follow certain extra patterns, since QuantConnect users can use them in their algorithms.

Generally modules should do one focused, specific role well. For example, combining risk control logic with [notifications](https://www.quantconnect.com/docs/live-trading/notifications) or placing orders outside execution models violates the general programming rule 'separation of concerns'. Keep each module doing one specific task and if you want to consider additional functionality add event handlers that users can bind to from their Algorithm instance.

By default production code should be silent unless there is a fatal exception. Because of this, [logging or debugging](https://www.quantconnect.com/docs/algorithm-reference/logging-and-debug) is not allowed inside LEAN framework modules. Additional [charting](https://www.quantconnect.com/docs/algorithm-reference/charting) inside the module consumes the resources and should not be included in a module as well.

## Initial Setup

* Setup a [GitHub](https://github.com/) account
* [Fork](https://help.github.com/articles/fork-a-repo/) the [repository](https://github.com/QuantConnect/Lean) of the project
* Clone your fork locally

```bash
$ git clone https://github.com/username/Lean.git
```

* Navigate to the QuantConnect Lean directory and add the upstream remote

```bash
$ cd Lean
$ git remote add upstream https://github.com/QuantConnect/Lean.git
```

The remote upstream branch links your fork of Lean with our master copy, so when you perform a `git pull --rebase` you'll be getting updates from our repository.

## Keeping your master up-to-date!
Now that you've defined the `remote upstream branch`, you can refresh your local copy of master with the following commands:

```bash
$ git checkout master
$ git pull --rebase
```

This will checkout your local master branch and then merge changes in from the remote upstream branch. We use [rebase](https://www.atlassian.com/git/tutorials/rewriting-history/git-rebase) to reduce noise from merge commits.

# Branching Model

If unfamiliar with git branches, please read this [short guide on branches](https://www.atlassian.com/git/tutorials/using-branches/).

The following names will be used to differentiate between the different repositories:

* **upstream** - The 'official' QuantConnect Lean [repository](https://github.com/QuantConnect/Lean.git) (what is on QuantConnect's GitHub account)
* **origin** - Your fork of the official repository on GitHub (what is on your GitHub account)
* **local** - This will be your local clone of **origin** (what is on your computer)

As a **contributor** you will push your completed **local** topic branch to **origin**. As a **contributor** you will pull your updates from **upstream**. As a **collaborator** (write-access) you will merge branches from **contributors** into **upstream**.

## Primary Branch

The upstream repository holds a single primary branch that we maintain:

* **upstream/master** - This is where main development takes place

## Topic Branches

Topic branches are for contributors to develop bug fixes and new features so that they can be easily merged to **master**. They must follow a few simple rules for consistency:

* Must branch off from **master**
* Must be merged back into **master**
* Consider using the GitHub issue number in the branch name

Topic branches should exist in your **local** and **origin** repositories only. Submitting a pull request will request a merge from your topic branch to our **upstream/master** branch.

## Working on topic branches

First create a new branch for the work you'd like to perform. When naming your branch, please use the following convention: `bug-<issue#>-<description>` or `feature-<issue#>-<description>`:

```bash
$ git checkout -b bug-123-short-issue-description
Switched to a new branch 'bug-123-short-issue-description'
```

Now perform some work and commit changes. Always review your changes before committing

```bash
$ git status
$ git diff
$ git add --all
$ git commit
```

You can push your changes to your fork's topic branch using:

```bash
$ git push origin bug-123-short-issue-description
```

When committing, be sure to follow [best practices](https://github.com/erlang/otp/wiki/Writing-good-commit-messages) writing good commit descriptions.

After performing some work you'll want to merge in changes from the **upstream/master**. You can use the following two commands in order to assist upstream merging:

```bash
$ git fetch upstream
$ git rebase upstream/master bug-123-short-issue-description
```

The `git fetch upstream` command will download the **upstream** repository to your computer but not merge it. The `rebase upstream/master bug-123-short-issue-description` command will [rebase](https://www.atlassian.com/git/tutorials/rewriting-history/git-commit--amend) your changes on top of **upstream/master**. This will make the review process easier for **collaborators**.

> CAUTION Please note that once you have pushed your branch remotely you MUST NOT rebase!

If you need to merge changes in after pushing your branch to **origin**, use the following:

```bash
$ git pull upstream master
```

When topic branches are finished and ready for review, they should be pushed back to **origin**.

```bash
$ git push origin bug-123-short-issue-description
To git@github.com:username/Lean.git
    * [new branch]       bug-123-short-issue-description -> bug-123-short-issue-description
```

Now you're ready to send a [pull request](https://help.github.com/articles/using-pull-requests/) from this branch to **upstream/master** and update the GitHub issue tracker to let a collaborator know that your branch is ready to be reviewed and merged.  If extra changes are required as part of the review process, make those changes on the topic branch and re-push. First re-checkout the topic branch you made your original changes on:

```bash
$ git checkout bug-123-short-issue-description
```

Now make responses to the review comments, commit, and re-push your changes:

```bash
$ git add --all
$ git commit
$ git push
```

```

### Source: `readme.md`
```markdown
<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/f3581da5-1983-4f6c-af5a-55c79b37913a">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/0f8022d5-952d-418c-9011-2644830137d2">
  <img alt="lean-header" width="100%">
</picture>
<br />
<br />

[![Build Status](https://github.com/QuantConnect/Lean/workflows/Build%20%26%20Test%20Lean/badge.svg)](https://github.com/QuantConnect/Lean/actions?query=workflow%3A%22Build%20%26%20Test%20Lean%22) &nbsp;&nbsp;&nbsp; [![Regression Tests](https://github.com/QuantConnect/Lean/workflows/Regression%20Tests/badge.svg)](https://github.com/QuantConnect/Lean/actions?query=workflow%3A%22Regression%20Tests%22) &nbsp;&nbsp;&nbsp; [![LEAN Forum](https://img.shields.io/badge/debug-LEAN%20Forum-53c82b.svg)](https://www.quantconnect.com/forum/discussions/1/lean) &nbsp;&nbsp;&nbsp; [![Discord Chat](https://img.shields.io/badge/chat-Discord-53c82b.svg)](https://www.quantconnect.com/discord)


[Lean Home][1] | [Documentation][2] | [Download Zip][3] | [Docker Hub][8] | [Nuget][9]

#

<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/09d7707d-619d-48e2-b6d9-ef2d2d61144b">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/aab2422c-f480-421d-9ad2-5a355843d82a">
  <img alt="features-header" width="100%">
</picture>

LEAN is an event-driven, professional-caliber algorithmic trading  platform built with a passion for elegant engineering and deep quant  concept modeling. Out-of-the-box alternative data and live-trading support.
<br/>
<br/>

<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/d0ca17eb-307f-4155-b989-9afe502845b9">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/9135fa86-c3e3-48e6-bbf9-de97f17afb52">
  <img alt="feature-list" width="100%">
</picture>

<br/>
<br/>

#

<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/f486e040-e350-4c9b-98c5-7b3902c0b7d8">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/d28fd3d4-dad8-4828-94a9-676ddb360bdd">
  <img alt="modular-header" width="100%">
</picture>
LEAN is modular in design, with each component pluggable and customizable. It ships with models for all major plug-in points.
<br/>
<br/>

<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/7989d185-45cd-4a40-acef-6ff61d9d82f6">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/5f9cc976-a715-495a-9977-87961509d2e0">
  <img alt="modular-architecture" width="100%">
</picture>

#

<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/9b7b7abf-b0f5-41a3-8a1b-a9400738b27a">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/1bb1dd23-dbc7-4a96-b556-edbae84012b5">
  <img alt="cli-header" width="100%">
</picture>

<img width="100%" alt="lean-animation" src="https://github.com/user-attachments/assets/09a32ba9-99ee-4fa9-9b33-d98dbf5d291f">

QuantConnect Lean CLI is a command-line interface tool for interacting with the Lean algorithmic trading engine, which is an open-source platform for backtesting and live trading algorithms in multiple financial markets. It allows developers to manage projects, run backtests, deploy live algorithms, and perform various other tasks related to algorithmic trading directly from the terminal. The CLI simplifies the workflow by automating tasks, enabling seamless integration with cloud services, and facilitating collaboration with the QuantConnect community. It's designed for quant developers who need a powerful and flexible tool to streamline their trading strategies. Please watch the [instructions videos](https://www.youtube.com/watch?v=QJibe1XpP-U&list=PLD7-B3LE6mz61Hojce6gKshv5-7Qo4y0r) to learn more.

### Installation

```
pip install lean
```


### Commands

Create a new project containing starter code

```
lean project-create
```

Run a local Jupyter Lab environment using Docker

```
lean research
```

Backtest a project locally using Docker

```
lean backtest
```

Optimize a project locally using Docker

```
lean optimize
```

Start live trading a project locally using Docker

```
lean live
```

Download the [LEAN CLI Cheat Sheet](https://cdn.quantconnect.com/i/tu/cli-cheat-sheet.pdf) for the full list of commands.

#

<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/85b548f8-9fd1-47f1-9b10-d73b3cfc6b23">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/b6866983-adac-4461-ac2f-8642a72ef2a5">
  <img alt="modular-architecture" width="100%">
</picture>
<br>

![diagram](https://github.com/user-attachments/assets/f482fae4-5908-4d95-a427-4b1d685c355c)

#

<picture >
  <source media="(prefers-color-scheme: dark)" srcset="https://github.com/user-attachments/assets/7b230a0d-6bf2-45bb-872e-c0faf4f1471e">
  <source media="(prefers-color-scheme: light)" srcset="https://github.com/user-attachments/assets/23b59138-aab5-43c3-91b0-20eff46ab21a">
  <img alt="modular-architecture" width="100%">
</picture>


This section will cover how to install lean locally for you to use in your environment. **For most users we strongly recommend the LEAN CLI which is prebuilt and runs on all platforms.** Refer to the following readme files for a detailed guide regarding using your local IDE with Lean.
<br/>

* [VS Code](.vscode/readme.md)
* [VS](.vs/readme.md)
  
To install locally, download the zip file with the [latest master](https://github.com/QuantConnect/Lean/archive/master.zip) and unzip it to your favorite location. Alternatively, install [Git](https://git-scm.com/downloads) and clone the repo:

```
git clone https://github.com/QuantConnect/Lean.git
cd Lean
```

### macOS 

NOTE: Visual Studio for Mac [has been discontinued](https://learn.microsoft.com/en-gb/visualstudio/releases/2022/what-happened-to-vs-for-mac), use Visual Studio Code instead

- Install [Visual Studio Code for Mac](https://code.visualstudio.com/download)
- Install the [C# Dev Kit extension](https://marketplace.visualstudio.com/items?itemName=ms-dotnettools.csdevkit)
- Install [dotnet 9 SDK](https://dotnet.microsoft.com/en-us/download/dotnet/9.0):
- To build the solution, either:
  - choose **Run Task** > **build** from the Panel task dropdown, or
  - from the command line run
    ```
    dotnet build
    ```
- To run the solution, either:
  - choose **Run and Debug** from the Activity Bar, then click **Launch**, or
  - click F5, or
  - from the command line run
    ```
    cd Launcher/bin/Debug
    dotnet QuantConnect.Lean.Launcher.dll
    ```

### Linux (Debian, Ubuntu)

- Install [dotnet 9](https://docs.microsoft.com/en-us/dotnet/core/install/linux):
- Compile Lean Solution:
```
dotnet build QuantConnect.Lean.sln
```
- Run Lean:
```
cd Launcher/bin/Debug
dotnet QuantConnect.Lean.Launcher.dll
```

### Windows

- Install [Visual Studio](https://www.visualstudio.com/en-us/downloads/download-visual-studio-vs.aspx)
- Open `QuantConnect.Lean.sln` in Visual Studio
- Build the solution by clicking Build Menu -> Build Solution (this should trigger the NuGet package restore)
- Press `F5` to run

### Python Support

A full explanation of the Python installation process can be found in the [Algorithm.Python](https://github.com/QuantConnect/Lean/tree/master/Algorithm.Python#quantconnect-python-algorithm-project) project.

### Local-Cloud Hybrid Development. 

Seamlessly develop locally in your favorite development environment, with full autocomplete and debugging support to quickly and easily identify problems with your strategy. Please see the [CLI Home](https://www.lean.io/cli) for more information.

## Issues and Feature Requests ##

Please submit bugs and feature requests as an issue to the [Lean Repository][5]. Before submitting an issue, please read the instructions to ensure it is not duplicated.

## Mailing List ## 

The mailing list for the project can be found on [LEAN Forum][6]. Please use this to ask for assistance with your installation and setup questions.

## Contributors and Pull Requests ##

Contributions are warmly welcomed, but we ask you to read the existing code to see how it is formatted and commented on and ensure contributions match the existing style. All code submissions must include accompanying tests. Please see the [contributor guidelines][7]. All accepted pull requests will get a $50 cloud credit on QuantConnect. Once your pull request has been merged, write to us at support@quantconnect.com with a link to your PR to claim your free live trading. QC <3 Open Source.

A huge thank you to all our contributors!

<br/>

<a href="https://github.com/QuantConnect/Lean/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=QuantConnect/Lean" />
</a>

## Acknowledgements ##

The open sourcing of QuantConnect would not have been possible without the support of the Pioneers. The Pioneers formed the core 100 early adopters of QuantConnect who subscribed and allowed us to launch the project into open source. 

Ryan H, Pravin B, Jimmie B, Nick C, Sam C, Mattias S, Michael H, Mark M, Madhan, Paul R, Nik M, Scott Y, BinaryExecutor.com, Tadas T, Matt B, Binumon P, Zyron, Mike O, TC, Luigi, Lester Z, Andreas H, Eugene K, Hugo P, Robert N, Christofer O, Ramesh L, Nicholas S, Jonathan E, Marc R, Raghav N, Marcus, Hakan D, Sergey M, Peter McE, Jim M, INTJCapital.com, Richard E, Dominik, John L, H. Orlandella, Stephen L, Risto K, E.Subasi, Peter W, Hui Z, Ross F, Archibald112, MooMooForex.com, Jae S, Eric S, Marco D, Jerome B, James B. Crocker, David Lypka, Edward T, Charlie Guse, Thomas D, Jordan I, Mark S, Bengt K, Marc D, Al C, Jan W, Ero C, Eranmn, Mitchell S, Helmuth V, Michael M, Jeremy P, PVS78, Ross D, Sergey K, John Grover, Fahiz Y, George L.Z., Craig E, Sean S, Brad G, Dennis H, Camila C, Egor U, David T, Cameron W, Napoleon Hernandez, Keeshen A, Daniel E, Daniel H, M.Patterson, Asen K, Virgil J, Balazs Trader, Stan L, Con L, Will D, Scott K, Barry K, Pawel D, S Ray, Richard C, Peter L, Thomas L., Wang H, Oliver Lee, Christian L..


  [1]: https://www.lean.io/ "Lean Open Source Home Page"
  [2]: https://www.lean.io/docs/ "Lean Documentation"
  [3]: https://github.com/QuantConnect/Lean/archive/master.zip
  [4]: https://www.quantconnect.com "QuantConnect"
  [5]: https://github.com/QuantConnect/Lean/issues
  [6]: https://www.quantconnect.com/forum/discussions/1/lean
  [7]: https://github.com/QuantConnect/Lean/blob/master/CONTRIBUTING.md
  [8]: https://hub.docker.com/orgs/quantconnect/repositories
  [9]: https://www.nuget.org/profiles/jaredbroad

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
