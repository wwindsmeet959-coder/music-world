.class public final LJ1/k;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LJ1/l;

.field public e:LI1/j;

.field public f:Ljava/lang/Object;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LJ1/l;

.field public i:I


# direct methods
.method public constructor <init>(LJ1/l;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LJ1/k;->h:LJ1/l;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LJ1/k;->g:Ljava/lang/Object;

    iget p1, p0, LJ1/k;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LJ1/k;->i:I

    iget-object p1, p0, LJ1/k;->h:LJ1/l;

    invoke-virtual {p1, p0}, LJ1/l;->a(Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
