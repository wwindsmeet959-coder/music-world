.class public final Lv0/A;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lv0/D;

.field public e:Ll/t;

.field public f:LS2/c;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lv0/D;

.field public i:I


# direct methods
.method public constructor <init>(Lv0/D;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lv0/A;->h:Lv0/D;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lv0/A;->g:Ljava/lang/Object;

    iget p1, p0, Lv0/A;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lv0/A;->i:I

    iget-object p1, p0, Lv0/A;->h:Lv0/D;

    invoke-virtual {p1, p0}, Lv0/D;->d(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
