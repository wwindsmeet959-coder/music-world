.class public final LT2/m;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LT2/d;

.field public e:Ljava/lang/Object;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LT2/d;

.field public h:I


# direct methods
.method public constructor <init>(LT2/d;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/m;->g:LT2/d;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/m;->f:Ljava/lang/Object;

    iget p1, p0, LT2/m;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/m;->h:I

    iget-object p1, p0, LT2/m;->g:LT2/d;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LT2/d;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
