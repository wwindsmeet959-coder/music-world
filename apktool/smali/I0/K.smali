.class public final LI0/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI0/M;
.implements LJ/X0;


# instance fields
.field public final d:LI0/e;


# direct methods
.method public constructor <init>(LI0/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/K;->d:LI0/e;

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    iget-object v0, p0, LI0/K;->d:LI0/e;

    iget-boolean v0, v0, LI0/e;->h:Z

    return v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LI0/K;->d:LI0/e;

    invoke-virtual {v0}, LI0/e;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
