.class public final Lj1/j;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lu3/u;

.field public e:Lu3/u;

.field public f:Lu3/C;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lj1/k;

.field public i:I


# direct methods
.method public constructor <init>(Lj1/k;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lj1/j;->h:Lj1/k;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lj1/j;->g:Ljava/lang/Object;

    iget p1, p0, Lj1/j;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lj1/j;->i:I

    iget-object p1, p0, Lj1/j;->h:Lj1/k;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lj1/k;->b(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
