.class public abstract LY2/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LV2/u;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LV2/u;

    const-string v1, "NO_OWNER"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY2/d;->a:LV2/u;

    return-void
.end method

.method public static a()LY2/c;
    .locals 2

    new-instance v0, LY2/c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LY2/c;-><init>(Z)V

    return-object v0
.end method
