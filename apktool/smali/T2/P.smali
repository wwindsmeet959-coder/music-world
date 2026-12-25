.class public final LT2/P;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LT2/Q;

.field public e:LT2/g;

.field public f:LT2/S;

.field public g:LQ2/X;

.field public h:Ljava/lang/Object;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LT2/Q;

.field public k:I


# direct methods
.method public constructor <init>(LT2/Q;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/P;->j:LT2/Q;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/P;->i:Ljava/lang/Object;

    iget p1, p0, LT2/P;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/P;->k:I

    iget-object p1, p0, LT2/P;->j:LT2/Q;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LT2/Q;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method
