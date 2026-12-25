.class public final LK1/i;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LK1/j;

.field public e:LK1/h;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LK1/j;

.field public h:I


# direct methods
.method public constructor <init>(LK1/j;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LK1/i;->g:LK1/j;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LK1/i;->f:Ljava/lang/Object;

    iget p1, p0, LK1/i;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LK1/i;->h:I

    iget-object p1, p0, LK1/i;->g:LK1/j;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LK1/j;->b(LP1/i;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
