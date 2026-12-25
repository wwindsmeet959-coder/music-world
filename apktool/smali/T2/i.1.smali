.class public final LT2/i;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ljava/lang/Throwable;

.field public synthetic e:Ljava/lang/Object;

.field public f:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/i;->e:Ljava/lang/Object;

    iget p1, p0, LT2/i;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/i;->f:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p0}, LT2/F;->c(LT2/T;Lh1/p;Ljava/lang/Throwable;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
