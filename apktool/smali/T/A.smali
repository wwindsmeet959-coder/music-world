.class public abstract LT/A;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:LT/A;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v0

    invoke-virtual {v0}, LT/i;->d()I

    move-result v0

    iput v0, p0, LT/A;->a:I

    return-void
.end method


# virtual methods
.method public abstract a(LT/A;)V
.end method

.method public abstract b()LT/A;
.end method
