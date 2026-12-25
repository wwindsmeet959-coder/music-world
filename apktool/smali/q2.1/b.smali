.class public final Lq2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/d;


# instance fields
.field public d:Lf3/n;

.field public e:Lu2/d;

.field public f:Ljava/lang/Object;


# virtual methods
.method public final getContext()Lu2/i;
    .locals 1

    sget-object v0, Lu2/j;->d:Lu2/j;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lq2/b;->e:Lu2/d;

    iput-object p1, p0, Lq2/b;->f:Ljava/lang/Object;

    return-void
.end method
