.class public abstract LV1/E0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LR/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LV1/D0;->d:LV1/D0;

    new-instance v1, LR/a;

    const v2, -0x216e9962

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, v0}, LR/a;-><init>(IZLq2/e;)V

    sput-object v1, LV1/E0;->a:LR/a;

    return-void
.end method
