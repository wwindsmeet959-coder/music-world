.class public final LT2/J;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LT2/K;

.field public static final b:LT2/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LT2/K;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LT2/K;-><init>(I)V

    sput-object v0, LT2/J;->a:LT2/K;

    new-instance v0, LT2/K;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LT2/K;-><init>(I)V

    sput-object v0, LT2/J;->b:LT2/K;

    return-void
.end method
