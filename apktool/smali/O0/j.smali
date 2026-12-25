.class public final LO0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO0/l;


# static fields
.field public static final a:LO0/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LO0/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LO0/j;->a:LO0/j;

    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    const/high16 v0, 0x7fc00000    # Float.NaN

    return v0
.end method

.method public final b()J
    .locals 2

    sget v0, Lc0/u;->i:I

    sget-wide v0, Lc0/u;->h:J

    return-wide v0
.end method

.method public final c()Lc0/p;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
