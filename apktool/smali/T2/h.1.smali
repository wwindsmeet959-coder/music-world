.class public final LT2/h;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LT2/g;

.field public e:LS2/s;

.field public f:LS2/c;

.field public g:Z

.field public synthetic h:Ljava/lang/Object;

.field public i:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/h;->h:Ljava/lang/Object;

    iget p1, p0, LT2/h;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/h;->i:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    invoke-static {p1, p1, v0, p0}, LT2/F;->h(LT2/g;LS2/i;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
