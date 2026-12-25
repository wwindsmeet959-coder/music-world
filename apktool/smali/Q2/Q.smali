.class public final LQ2/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/S;


# instance fields
.field public final d:LQ2/h0;


# direct methods
.method public constructor <init>(LQ2/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ2/Q;->d:LQ2/h0;

    return-void
.end method


# virtual methods
.method public final c()LQ2/h0;
    .locals 1

    iget-object v0, p0, LQ2/Q;->d:LQ2/h0;

    return-object v0
.end method

.method public final isActive()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
