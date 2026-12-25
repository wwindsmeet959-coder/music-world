.class public final LU2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/d;


# static fields
.field public static final d:LU2/r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LU2/r;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LU2/r;->d:LU2/r;

    return-void
.end method


# virtual methods
.method public final getContext()Lu2/i;
    .locals 1

    sget-object v0, Lu2/j;->d:Lu2/j;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method
