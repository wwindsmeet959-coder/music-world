.class public final LT2/r;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LC/J;

.field public synthetic e:Ljava/lang/Object;

.field public f:I

.field public final synthetic g:LC/J;

.field public h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LC/J;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/r;->g:LC/J;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/r;->e:Ljava/lang/Object;

    iget p1, p0, LT2/r;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/r;->f:I

    iget-object p1, p0, LT2/r;->g:LC/J;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LC/J;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
