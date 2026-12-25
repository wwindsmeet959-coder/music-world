.class public final LJ1/j;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LJ1/l;

.field public f:I


# direct methods
.method public constructor <init>(LJ1/l;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LJ1/j;->e:LJ1/l;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LJ1/j;->d:Ljava/lang/Object;

    iget p1, p0, LJ1/j;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LJ1/j;->f:I

    iget-object p1, p0, LJ1/j;->e:LJ1/l;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LJ1/l;->b(Lh3/u;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
