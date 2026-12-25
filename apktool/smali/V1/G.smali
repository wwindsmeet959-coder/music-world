.class public final LV1/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/I;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LV1/G;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final b()V
    .locals 0

    return-void
.end method

.method private final c()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget v0, p0, LV1/G;->a:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    sget-object v0, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    invoke-virtual {v0}, Lcom/ar/music/app/playback/LaunchSound;->stop()V

    :pswitch_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
