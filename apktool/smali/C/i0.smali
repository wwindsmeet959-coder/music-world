.class public abstract LC/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/z;

.field public static final b:LC/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    sget-object v0, LC/M;->g:LC/M;

    sget-object v1, LJ/W;->i:LJ/W;

    new-instance v2, LJ/z;

    invoke-direct {v2, v1, v0}, LJ/z;-><init>(LJ/M0;LD2/a;)V

    sput-object v2, LC/i0;->a:LJ/z;

    const-wide v0, 0xff4286f4L

    invoke-static {v0, v1}, Lc0/p;->d(J)J

    move-result-wide v0

    new-instance v2, LC/h0;

    const v3, 0x3ecccccd    # 0.4f

    invoke-static {v3, v0, v1}, Lc0/u;->c(FJ)J

    move-result-wide v3

    invoke-direct {v2, v0, v1, v3, v4}, LC/h0;-><init>(JJ)V

    sput-object v2, LC/i0;->b:LC/h0;

    return-void
.end method
