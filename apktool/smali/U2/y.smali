.class public final LU2/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/d;
.implements Lw2/d;


# instance fields
.field public final d:Lu2/d;

.field public final e:Lu2/i;


# direct methods
.method public constructor <init>(Lu2/d;Lu2/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU2/y;->d:Lu2/d;

    iput-object p2, p0, LU2/y;->e:Lu2/i;

    return-void
.end method


# virtual methods
.method public final getCallerFrame()Lw2/d;
    .locals 2

    iget-object v0, p0, LU2/y;->d:Lu2/d;

    instance-of v1, v0, Lw2/d;

    if-eqz v1, :cond_0

    check-cast v0, Lw2/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final getContext()Lu2/i;
    .locals 1

    iget-object v0, p0, LU2/y;->e:Lu2/i;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LU2/y;->d:Lu2/d;

    invoke-interface {v0, p1}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
