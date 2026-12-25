.class public final Lj1/g;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lj1/i;

.field public e:Lj1/c;

.field public f:Z

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lj1/i;

.field public i:I


# direct methods
.method public constructor <init>(Lj1/i;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lj1/g;->h:Lj1/i;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lj1/g;->g:Ljava/lang/Object;

    iget p1, p0, Lj1/g;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lj1/g;->i:I

    iget-object p1, p0, Lj1/g;->h:Lj1/i;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lj1/i;->a(Lh1/b0;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
